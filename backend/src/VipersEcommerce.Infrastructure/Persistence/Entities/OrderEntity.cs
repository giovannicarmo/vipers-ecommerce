namespace VipersEcommerce.Infrastructure.Persistence.Entities;

public class OrderEntity
{
    public int Id { get; set; }
    public int CustomerId { get; set; }
    public DateTime CreatedAt { get; set; }
    public decimal TotalAmount { get; set; }
    public CustomerEntity Customer { get; set; } = null!;
    public List<OrderProductEntity> OrderProducts { get; set; } = new();
}
