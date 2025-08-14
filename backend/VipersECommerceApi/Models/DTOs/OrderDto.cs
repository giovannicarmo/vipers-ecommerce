namespace VipersECommerceApi.Models.DTOs;

public class OrderDto
{
    public int Id { get; set; }
    public int CustomerId { get; set; }
    public DateTime CreatedAt { get; set; }
    public List<OrderProductDto> OrderProducts { get; set; }
    public decimal TotalAmount { get; set; }
}