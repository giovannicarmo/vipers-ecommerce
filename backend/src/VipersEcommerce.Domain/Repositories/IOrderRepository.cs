using VipersEcommerce.Domain.Entities;

namespace VipersEcommerce.Domain.Repositories;

public interface IOrderRepository
{
    Task<Order> CreateAsync(Order order);
    Task<IEnumerable<Order>> GetAllByCustomerIdAsync(int customerId);
}
