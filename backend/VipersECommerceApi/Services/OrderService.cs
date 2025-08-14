using AutoMapper;
using Microsoft.EntityFrameworkCore;
using VipersECommerceApi.Exceptions;
using VipersECommerceApi.Models;
using VipersECommerceApi.Models.DTOs;
using VipersECommerceApi.Repositories;

namespace VipersECommerceApi.Services;

public class OrderService : IOrderService
{

    private readonly ILogger<OrderService> _logger;
    private readonly IMapper _mapper;
    private readonly IOrderRepository _orderRepo;
    private readonly ICustomerService _customerService;
    private readonly IProductService _productService;

    public OrderService(ILogger<OrderService> logger, IMapper mapper, IOrderRepository orderRepo, ICustomerService customerService, IProductService productService)
    {
        _logger = logger;
        _mapper = mapper;
        _orderRepo = orderRepo;
        _customerService = customerService;
        _productService = productService;
    }


    public async Task<IEnumerable<OrderDto>> GetByCustomerIdAsync(int customerId)
    {
        var orders = await _orderRepo.GetAllByCustomerIdAsync(customerId);

        return _mapper.Map<IEnumerable<OrderDto>>(orders);
    }

    public async Task<OrderDto> ConcludeAsync(OrderDto dto)
    {
        _logger.LogInformation("Concluding order for customer ID {CustomerId}", dto.CustomerId);
        try
        {
            var customer = await GetCustomerOrThrowAsync(dto.CustomerId);
            var products = await _productService.GetAllAndCreateNewOnes(
                [.. dto.OrderProducts.Select(op => op.Product)]
            );

            var orderProducts = BuildOrderProducts(dto, products);
            var newOrder = new Order(customer, orderProducts);

            await _orderRepo.CreateAsync(newOrder);

            _logger.LogInformation("Order created successfully: {OrderId}", newOrder.Id);
            return _mapper.Map<OrderDto>(newOrder);
        }
        catch (Exception e)
        {
            _logger.LogError(e, "Error creating order for customer Id {CustomerId}", dto.CustomerId);
            throw;
        }
    }

    private async Task<Customer> GetCustomerOrThrowAsync(int customerId)
    {
        var customer = await _customerService.GetByIdAsync(customerId);
        if (customer == null)
            throw new BusinessException($"Customer with ID {customerId} not found.");
        return customer;
    }

    private List<OrderProduct> BuildOrderProducts(OrderDto dto, IEnumerable<Product> products)
    {
        return [.. dto.OrderProducts.Select(opDto =>
        {
            var product = products.FirstOrDefault(p => p.Id == opDto.Product.Id)
                ?? throw new BusinessException($"Product with ID {opDto.Product.Id} not found.");
            return new OrderProduct
            {
                ProductId = product.Id,
                Product = product,
                Quantity = opDto.Quantity
            };
        })];
    }
}
