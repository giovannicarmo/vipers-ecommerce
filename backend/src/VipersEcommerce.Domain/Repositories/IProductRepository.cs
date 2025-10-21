using VipersEcommerce.Domain.Entities;

namespace VipersEcommerce.Domain.Repositories;

public interface IProductRepository
{
    Task<IEnumerable<Product>> CreateManyAsync(IEnumerable<Product> products);
    Task<IEnumerable<Product>> GetAllByIdsAsync(IEnumerable<int> ids);
}
