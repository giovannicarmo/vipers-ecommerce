using Microsoft.EntityFrameworkCore;
using VipersECommerceApi.Data;
using VipersECommerceApi.Models;
using VipersECommerceApi.Repositories;

namespace VipersECommerceApi.Repositories;

public class OrderRepository : IOrderRepository
{
    private readonly ApplicationDbContext _context;

    public OrderRepository(ApplicationDbContext context)
    {
        _context = context;
    }

    public async Task<Order> CreateAsync(Order order)
    {
        await _context.Orders.AddAsync(order);
        await _context.SaveChangesAsync();
        return order;
    }

    public async Task<IEnumerable<Order>> GetAllByCustomerIdAsync(int customerId)
          => await _context.Orders
              .Include(o => o.OrderProducts)
              .ThenInclude(op => op.Product)
              .Where(o => o.CustomerId == customerId)
              .OrderByDescending(o => o.Id)
              .ToListAsync();
}

