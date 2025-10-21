using VipersEcommerce.Application.Products.DTOs;

namespace VipersEcommerce.Application.Orders.DTOs;

public class OrderProductDto
{
    public int OrderId { get; set; }
    public required ProductDto Product { get; set; }
    public int Quantity { get; set; }
}
