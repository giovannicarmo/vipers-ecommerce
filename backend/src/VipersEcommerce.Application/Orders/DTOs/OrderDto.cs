namespace VipersEcommerce.Application.Orders.DTOs;

public class OrderDto
{
    public int Id { get; set; }
    public int CustomerId { get; set; }
    public DateTime CreatedAt { get; set; }
    public List<OrderProductDto> OrderProducts { get; set; } = new();
    public decimal TotalAmount { get; set; }
}
