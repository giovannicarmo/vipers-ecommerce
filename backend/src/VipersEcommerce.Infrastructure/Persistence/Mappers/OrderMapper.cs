using VipersEcommerce.Domain.Entities;
using VipersEcommerce.Infrastructure.Persistence.Entities;

namespace VipersEcommerce.Infrastructure.Persistence.Mappers;

public static class OrderMapper
{
    public static OrderEntity ToEntity(Order domain)
    {
        var entity = new OrderEntity
        {
            Id = domain.Id,
            CustomerId = domain.CustomerId,
            CreatedAt = domain.CreatedAt,
            TotalAmount = domain.TotalAmount,
            OrderProducts = domain.OrderProducts.Select(op => new OrderProductEntity
            {
                OrderId = op.OrderId,
                ProductId = op.ProductId,
                Quantity = op.Quantity
            }).ToList()
        };

        return entity;
    }

    public static Order ToDomain(OrderEntity entity)
    {
        var orderProducts = entity.OrderProducts.Select(op =>
            OrderProduct.Restore(op.OrderId, op.ProductId, op.Quantity, op.Product.Price)
        ).ToList();

        return Order.Restore(
            entity.Id,
            entity.CustomerId,
            entity.CreatedAt,
            entity.TotalAmount,
            orderProducts
        );
    }
}
