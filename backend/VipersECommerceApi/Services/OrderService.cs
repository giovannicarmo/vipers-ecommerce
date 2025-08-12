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
    private readonly DbContext _context;

    public OrderService(ILogger<OrderService> logger, IMapper mapper, IOrderRepository orderRepo, ICustomerService customerService, IProductService productService, DbContext context)
    {
        _logger = logger;
        _mapper = mapper;
        _orderRepo = orderRepo;
        _customerService = customerService;
        _productService = productService;
        _context = context;
    }


    public async Task<IEnumerable<OrderDto>> GetByCustomerIdAsync(int customerId)
    {
        var orders = await _orderRepo.GetAllByCustomerIdAsync(customerId);

        return _mapper.Map<IEnumerable<OrderDto>>(orders);
    }

    public async Task<OrderDto> ConcludeAsync(OrderDto dto)
    {
        _logger.LogInformation("Concluding order for customer ID {CustomerId}", dto.CustomerId);
        await using var transaction = await _context.Database.BeginTransactionAsync();

        try
        {
            var customer = await _customerService.GetByIdAsync(dto.CustomerId);

            if (customer == null)
            {
                _logger.LogError("Customer with ID {CustomerId} not found.", dto.CustomerId);
                throw new BusinessException("Customer not found.");
            }

            var products = await _productService.GetAllAndCreateNewOnes(dto.OrderProducts.Select(op => op.Product).ToList());

            _logger.LogInformation("Creating order products for customer {CustomerId}", dto.CustomerId);
            var orderProducts = dto.OrderProducts.Select(opDto => new OrderProduct
            {
                ProductId = opDto.Product.Id,
                Product = products.First(p => p.Id == opDto.Product.Id),
                Quantity = opDto.Quantity
            }).ToList();

            var newOrder = new Order(customer, orderProducts);
            await _orderRepo.CreateAsync(newOrder);

            await transaction.CommitAsync();

            _logger.LogInformation("Order created successfully: {OrderId}", newOrder.Id);
            return _mapper.Map<OrderDto>(newOrder);
        }
        catch (Exception e)
        {
            _logger.LogError("Error creating order for customer Id {CustomerId} \n Cause: {ErrorMessage}", dto.CustomerId, e.Message);
            await transaction.RollbackAsync();
            throw;
        }
    }


}
