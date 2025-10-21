namespace VipersEcommerce.Domain.Entities;

public sealed class OrderProduct
{
    public int OrderId { get; private set; }
    public int ProductId { get; private set; }
    public int Quantity { get; private set; }
    public decimal Price { get; private set; }

    private OrderProduct(int orderId, int productId, int quantity, decimal price)
    {
        OrderId = orderId;
        ProductId = productId;
        Quantity = quantity;
        Price = price;
    }

    public static OrderProduct Create(int productId, int quantity, decimal price)
    {
        return new OrderProduct(0, productId, quantity, price);
    }

    public static OrderProduct Restore(int orderId, int productId, int quantity, decimal price)
    {
        return new OrderProduct(orderId, productId, quantity, price);
    }
}
