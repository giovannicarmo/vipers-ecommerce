using VipersECommerceApi.Models;

namespace VipersECommerceApi.Repositories;

public interface ICustomerRepository
{
    Task<Customer?> GetByEmailAsync(string email);
    Task<Customer> CreateAsync(Customer customer);
}