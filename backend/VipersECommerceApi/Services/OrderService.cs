using AutoMapper;
using VipersECommerceApi.Data;
using VipersECommerceApi.Models;
using VipersECommerceApi.Models.DTOs;
using VipersECommerceApi.Repositories.Interfaces;

namespace VipersECommerceApi.Services;

public class OrderService : IOrderService
{

    private readonly ILogger<OrderService> _logger;
    private readonly IMapper _mapper;
    private readonly IOrderRepository _orderRepo;
    private readonly IOrderProductRepository _orderProductRepo;
    private readonly ApplicationDbContext _context;

    public OrderService(ILogger<OrderService> logger, IMapper mapper, IOrderRepository orderRepo, IOrderProductRepository orderProductRepo, ApplicationDbContext context)
    {
        _logger = logger;
        _mapper = mapper;
        _orderRepo = orderRepo;
        _orderProductRepo = orderProductRepo;
        _context = context;
    }


    public async Task<IEnumerable<OrderDto>> GetByCustomerIdAsync(int customerId)
    {
        var orders = await _orderRepo.GetAllByCustomerIdAsync(customerId);

        return _mapper.Map<IEnumerable<OrderDto>>(orders);
    }



    public async Task<OrderDto> ConcludeAsync(OrderDto order)
    {
        using var transaction = await _context.Database.BeginTransactionAsync();

        try
        {
            // ✅ Run validations before saving
            // if (orderProducts == null || !orderProducts.Any())
            //     throw new Exception("Order must have at least one product.");

            await _context.Orders.AddAsync(order);
            await _context.SaveChangesAsync(); // Still inside the transaction

            foreach (var op in orderProducts)
            {
                op.OrderId = order.Id;
                await _context.OrderProducts.AddAsync(op);
            }

            await _context.SaveChangesAsync(); // Persist all products in transaction

            await transaction.CommitAsync(); // ✅ Commit if everything is OK

            return order;
        }
        catch
        {
            await transaction.RollbackAsync(); // ❌ Undo all DB changes
            throw;
        }
    }
}
