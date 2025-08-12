using VipersECommerceApi.Models;

namespace VipersECommerceApi.Repositories;

public interface IProductRepository
{
    Task<Product> CreateAsync(Product product);
    Task<Product?> GetAsync(int id);
    Task<IEnumerable<Product>> GetAllAsync();

    Task SaveChangesAsync();
}