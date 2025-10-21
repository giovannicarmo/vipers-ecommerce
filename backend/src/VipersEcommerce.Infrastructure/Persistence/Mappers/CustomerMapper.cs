using VipersEcommerce.Domain.Entities;
using VipersEcommerce.Infrastructure.Persistence.Entities;

namespace VipersEcommerce.Infrastructure.Persistence.Mappers;

public static class CustomerMapper
{
    public static CustomerEntity ToEntity(Customer domain)
    {
        return new CustomerEntity
        {
            Id = domain.Id,
            Name = domain.Name,
            Email = domain.Email
        };
    }

    public static Customer ToDomain(CustomerEntity entity)
    {
        return Customer.Restore(entity.Id, entity.Name, entity.Email);
    }
}
