namespace VipersECommerceApi.Models;

public class Order
{
    public int Id { get; set; }
    public int CustomerId { get; set; }
    public DateTime CreatedAt { get; set; }
    public required Customer Customer { get; set; }
    public List<OrderProduct> OrderProducts { get; set; } = new();
}