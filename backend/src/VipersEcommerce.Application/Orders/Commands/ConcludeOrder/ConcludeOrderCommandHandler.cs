using AutoMapper;
using MediatR;
using Microsoft.Extensions.Logging;
using VipersEcommerce.Application.Orders.DTOs;
using VipersEcommerce.Domain.Common;
using VipersEcommerce.Domain.Entities;
using VipersEcommerce.Domain.Repositories;

namespace VipersEcommerce.Application.Orders.Commands.ConcludeOrder;

public class ConcludeOrderCommandHandler : IRequestHandler<ConcludeOrderCommand, Result<OrderDto>>
{
    private readonly IOrderRepository _orderRepository;
    private readonly ICustomerRepository _customerRepository;
    private readonly IProductRepository _productRepository;
    private readonly IMapper _mapper;
    private readonly ILogger<ConcludeOrderCommandHandler> _logger;

    public ConcludeOrderCommandHandler(
        IOrderRepository orderRepository,
        ICustomerRepository customerRepository,
        IProductRepository productRepository,
        IMapper mapper,
        ILogger<ConcludeOrderCommandHandler> logger)
    {
        _orderRepository = orderRepository;
        _customerRepository = customerRepository;
        _productRepository = productRepository;
        _mapper = mapper;
        _logger = logger;
    }

    public async Task<Result<OrderDto>> Handle(ConcludeOrderCommand request, CancellationToken cancellationToken)
    {
        try
        {
            var dto = request.OrderDto;
            _logger.LogInformation("Concluding order for customer ID {CustomerId}", dto.CustomerId);

            // Validate customer exists
            var customer = await _customerRepository.GetByIdAsync(dto.CustomerId);
            if (customer == null)
            {
                return Result<OrderDto>.Failure($"Customer with ID {dto.CustomerId} not found", ResultErrorType.NotFound);
            }

            // Get or create products
            var productDtos = dto.OrderProducts.Select(op => op.Product).ToList();
            var existingProducts = (await _productRepository.GetAllByIdsAsync(productDtos.Select(p => p.Id))).ToList();
            var existingProductIds = existingProducts.Select(p => p.Id).ToHashSet();

            // Create new products if needed
            var newProductDtos = productDtos.Where(p => !existingProductIds.Contains(p.Id)).ToList();
            if (newProductDtos.Any())
            {
                var newProducts = newProductDtos
                    .Select(p => Product.Create(p.Title ?? "", p.Price, p.Description ?? ""))
                    .ToList();

                _logger.LogInformation("Creating new products: {Products}", string.Join(", ", newProducts.Select(p => p.Title)));
                var createdProducts = await _productRepository.CreateManyAsync(newProducts);
                existingProducts.AddRange(createdProducts);
            }

            // Build order products with domain entities
            var orderProducts = new List<OrderProduct>();
            foreach (var opDto in dto.OrderProducts)
            {
                var product = existingProducts.FirstOrDefault(p => p.Id == opDto.Product.Id);
                if (product == null)
                {
                    return Result<OrderDto>.Failure($"Product with ID {opDto.Product.Id} not found", ResultErrorType.NotFound);
                }

                orderProducts.Add(OrderProduct.Create(product.Id, opDto.Quantity, product.Price));
            }

            // Create the order
            var order = Order.Create(customer.Id, orderProducts);
            var createdOrder = await _orderRepository.CreateAsync(order);

            _logger.LogInformation("Order created successfully: {OrderId}", createdOrder.Id);

            // Map to DTO with products
            var resultDto = _mapper.Map<OrderDto>(createdOrder);
            resultDto.OrderProducts = dto.OrderProducts.Select((opDto, index) => new OrderProductDto
            {
                OrderId = createdOrder.Id,
                Product = opDto.Product,
                Quantity = opDto.Quantity
            }).ToList();

            return Result<OrderDto>.Success(resultDto);
        }
        catch (Domain.Exceptions.ValidationException ex)
        {
            _logger.LogWarning(ex, "Validation error creating order for customer {CustomerId}", request.OrderDto.CustomerId);
            return Result<OrderDto>.Failure(ex.Message, ResultErrorType.Validation);
        }
        catch (Exception ex)
        {
            _logger.LogError(ex, "Error creating order for customer {CustomerId}", request.OrderDto.CustomerId);
            return Result<OrderDto>.Failure("An error occurred while processing the order", ResultErrorType.Business);
        }
    }
}
