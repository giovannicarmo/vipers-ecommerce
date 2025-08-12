namespace VipersECommerceApi.Models.DTOs;

public class OrderProductDto
{
    public int OrderId { get; set; }
    // public int ProductId { get; set; }
    public required ProductDto Product { get; set; }
    public int Quantity { get; set; }
}