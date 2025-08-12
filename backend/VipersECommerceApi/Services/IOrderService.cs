
using VipersECommerceApi.Models.DTOs;

namespace VipersECommerceApi.Services;

public interface IOrderService
{
    Task<OrderDto> ConcludeAsync(int orderId);
    Task<List<OrderDto>> GetByCustomerIdAsync();
}