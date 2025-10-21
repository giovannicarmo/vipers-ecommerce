using VipersEcommerce.Domain.Entities;
using VipersEcommerce.Infrastructure.Persistence.Entities;

namespace VipersEcommerce.Infrastructure.Persistence.Mappers;

public static class ProductMapper
{
    public static ProductEntity ToEntity(Product domain)
    {
        return new ProductEntity
        {
            Id = domain.Id,
            Title = domain.Title,
            Price = domain.Price,
            Description = domain.Description
        };
    }

    public static Product ToDomain(ProductEntity entity)
    {
        return Product.Restore(entity.Id, entity.Title, entity.Price, entity.Description);
    }
}
