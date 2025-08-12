
using VipersECommerceApi.Models;
using VipersECommerceApi.Models.DTOs;

namespace VipersECommerceApi.Services;

public interface ICustomerService
{
    Task<Customer?> GetByIdAsync(int id);
    Task<CustomerDto> GetDtoByIdAsync(int id);
    Task<CustomerDto> LoginOrRegisterAsync(CustomerDto customerDto);
}