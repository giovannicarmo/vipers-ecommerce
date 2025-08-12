using VipersECommerceApi.Models;

namespace VipersECommerceApi.Repositories.Interfaces;

public interface ICustomerRepository
{
    Task<Customer?> GetByEmailAsync(string email);
    Task<Customer> CreateAsync(Customer customer);
}