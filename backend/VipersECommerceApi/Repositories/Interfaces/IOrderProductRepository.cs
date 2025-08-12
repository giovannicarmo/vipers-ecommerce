using VipersECommerceApi.Models;

namespace VipersECommerceApi.Repositories.Interfaces;

public interface IOrderProductRepository
{
    Task CreateAsync(OrderProduct orderProduct);
    Task<IEnumerable<OrderProduct>> GetByOrderIdAsync(int orderId);
    Task SaveChangesAsync();
}