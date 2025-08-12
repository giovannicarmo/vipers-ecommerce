namespace VipersECommerceApi.Models.DTOs;

public class OrderDto
{
    public int Id { get; set; }
    public int CustomerId { get; set; }
    public DateTime CreatedAt { get; set; }
    public CustomerDto Customer { get; set; }
    public List<OrderProductDto> OrderProducts { get; set; }
}