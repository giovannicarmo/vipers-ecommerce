using AutoMapper;
using Microsoft.EntityFrameworkCore;
using VipersECommerceApi.Data;
using VipersECommerceApi.Exceptions;
using VipersECommerceApi.Models;
using VipersECommerceApi.Models.DTOs;
using VipersECommerceApi.Repositories.Interfaces;

namespace VipersECommerceApi.Services;

public class OrderService : IOrderService
{

    private readonly ILogger<OrderService> _logger;
    private readonly IMapper _mapper;
    private readonly IOrderRepository _orderRepo;
    private readonly ICustomerService _customerService;
    private readonly DbContext _context;

    public OrderService(ILogger<OrderService> logger, IMapper mapper, IOrderRepository orderRepo, ICustomerService customerService, DbContext context)
    {
        _logger = logger;
        _mapper = mapper;
        _orderRepo = orderRepo;
        _customerService = customerService;
        _context = context;
    }


    public async Task<IEnumerable<OrderDto>> GetByCustomerIdAsync(int customerId)
    {
        var orders = await _orderRepo.GetAllByCustomerIdAsync(customerId);

        return _mapper.Map<IEnumerable<OrderDto>>(orders);
    }

    public async Task<OrderDto> ConcludeAsync(OrderDto dto)
    {
        await using var transaction = await _context.Database.BeginTransactionAsync();

        try
        {
            var customer = await _customerService.GetByIdAsync(dto.Customer.Id)
                ?? throw new ValidationException("Customer not found.");

            // ✅ Get all product IDs from order DTO
            var productIds = dto.OrderProducts.Select(op => op.Product.Id).ToList();

            // ✅ Fetch existing products from DB in one go
            var existingProducts = await _context.Products
                .Where(p => productIds.Contains(p.Id))
                .ToListAsync();

            // ✅ Find products that are missing in DB
            var missingProductsDtos = dto.OrderProducts
                .Select(op => op.Product)
                .Where(pd => !existingProducts.Any(ep => ep.Id == pd.Id))
                .ToList();

            // ✅ Map missing products and add in bulk
            var newProducts = _mapper.Map<List<Product>>(missingProductsDtos);
            if (newProducts.Any())
            {
                await _context.Products.AddRangeAsync(newProducts);
                await _context.SaveChangesAsync(); // one save for all new products
                existingProducts.AddRange(newProducts); // track them together
            }

            // ✅ Build OrderProducts linking to tracked Product entities
            var orderProducts = dto.OrderProducts.Select(opDto => new OrderProduct
            {
                ProductId = opDto.Product.Id,
                Product = existingProducts.First(p => p.Id == opDto.Product.Id),
                Quantity = opDto.Quantity
            }).ToList();

            // ✅ Create and save order
            var newOrder = new Order(customer, orderProducts);
            await _context.Orders.AddAsync(newOrder);
            await _context.SaveChangesAsync(); // saves order + orderProducts

            // ✅ Commit transaction
            await transaction.CommitAsync();

            return _mapper.Map<OrderDto>(newOrder);
        }
        catch
        {
            await transaction.RollbackAsync();
            throw;
        }
    }


}
