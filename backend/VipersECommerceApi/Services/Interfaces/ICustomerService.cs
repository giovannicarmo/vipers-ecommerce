
using VipersECommerceApi.Models;
using VipersECommerceApi.Models.DTOs;

namespace VipersECommerceApi.Services;

public interface ICustomerService
{
    Task<CustomerDto> GetByIdAsync(int id);
    Task<CustomerDto> LoginOrRegisterAsync(CustomerDto customerDto);
}