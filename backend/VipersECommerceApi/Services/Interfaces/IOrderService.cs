
using VipersECommerceApi.Models.DTOs;

namespace VipersECommerceApi.Services;

public interface IOrderService
{
    Task<IEnumerable<OrderDto>> GetByCustomerIdAsync(int customerId);
    Task<OrderDto> ConcludeAsync(OrderDto order);
}