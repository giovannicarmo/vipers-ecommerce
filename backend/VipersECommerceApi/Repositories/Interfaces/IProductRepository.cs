using VipersECommerceApi.Models;

namespace VipersECommerceApi.Repositories;

public interface IProductRepository
{
    Task<IEnumerable<Product>> CreateManyAsync(IEnumerable<Product> products);
    Task<IEnumerable<Product>> GetAllByIdsAsync(IEnumerable<int> ids);
}