using VipersECommerceApi.Models;

namespace VipersECommerceApi.Repositories.Interfaces;

public interface IOrderRepository
{
    Task<Order> CreateAsync(Order order);
    Task<IEnumerable<Order>> GetAllByCustomerIdAsync(int customerId);
    Task SaveChangesAsync();
}
