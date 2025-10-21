using Microsoft.EntityFrameworkCore;
using VipersEcommerce.Domain.Entities;
using VipersEcommerce.Domain.Repositories;
using VipersEcommerce.Infrastructure.Persistence.Mappers;

namespace VipersEcommerce.Infrastructure.Persistence.Repositories;

public class OrderRepository : IOrderRepository
{
    private readonly ApplicationDbContext _context;

    public OrderRepository(ApplicationDbContext context)
    {
        _context = context;
    }

    public async Task<Order> CreateAsync(Order order)
    {
        var entity = OrderMapper.ToEntity(order);
        _context.Orders.Add(entity);
        await _context.SaveChangesAsync();
        
        return OrderMapper.ToDomain(entity);
    }

    public async Task<IEnumerable<Order>> GetAllByCustomerIdAsync(int customerId)
    {
        var entities = await _context.Orders
            .Include(o => o.OrderProducts)
            .ThenInclude(op => op.Product)
            .Where(o => o.CustomerId == customerId)
            .ToListAsync();
        
        return entities.Select(OrderMapper.ToDomain);
    }
}
