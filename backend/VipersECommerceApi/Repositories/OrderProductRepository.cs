using Microsoft.EntityFrameworkCore;
using VipersECommerceApi.Data;
using VipersECommerceApi.Models;
using VipersECommerceApi.Repositories.Interfaces;

namespace VipersECommerceApi.Repositories;

public class OrderProductRepository : IOrderProductRepository
{
    private readonly ApplicationDbContext _context;

    public OrderProductRepository(ApplicationDbContext context)
    {
        _context = context;
    }

    public async Task CreateAsync(OrderProduct orderProduct)
    {
        await _context.OrderProducts.AddAsync(orderProduct);
    }

    public async Task<IEnumerable<OrderProduct>> GetByOrderIdAsync(int orderId)
    {
        return await _context.OrderProducts
            .Include(op => op.Product)
            .Where(op => op.OrderId == orderId)
            .ToListAsync();
    }

    public async Task SaveChangesAsync()
    {
        await _context.SaveChangesAsync();
    }
}