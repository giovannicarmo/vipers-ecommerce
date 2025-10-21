using VipersEcommerce.Domain.Common;
using VipersEcommerce.Domain.Exceptions;

namespace VipersEcommerce.Domain.Entities;

public sealed class Order : IEntity
{
    public int Id { get; private set; }
    public int CustomerId { get; private set; }
    public DateTime CreatedAt { get; private set; }
    public decimal TotalAmount { get; private set; }
    public List<OrderProduct> OrderProducts { get; private set; } = new();

    private Order(int id, int customerId, DateTime createdAt, decimal totalAmount, List<OrderProduct> orderProducts)
    {
        Id = id;
        CustomerId = customerId;
        CreatedAt = createdAt;
        TotalAmount = totalAmount;
        OrderProducts = orderProducts;
    }

    public static Order Create(int customerId, List<OrderProduct> orderProducts)
    {
        Validate(customerId, orderProducts);
        var totalAmount = CalculateTotalAmount(orderProducts);
        return new Order(0, customerId, DateTime.UtcNow, totalAmount, orderProducts);
    }

    public static Order Restore(int id, int customerId, DateTime createdAt, decimal totalAmount, List<OrderProduct> orderProducts)
    {
        return new Order(id, customerId, createdAt, totalAmount, orderProducts);
    }

    private static void Validate(int customerId, List<OrderProduct> orderProducts)
    {
        if (customerId <= 0)
            throw new ValidationException("Order must have a valid customer.");

        if (orderProducts == null || orderProducts.Count == 0)
            throw new ValidationException("Order must have at least one product.");
    }

    private static decimal CalculateTotalAmount(List<OrderProduct> orderProducts)
    {
        return orderProducts.Sum(op => op.Price * op.Quantity);
    }
}
