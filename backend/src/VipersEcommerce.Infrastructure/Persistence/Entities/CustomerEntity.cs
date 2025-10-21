namespace VipersEcommerce.Infrastructure.Persistence.Entities;

public class CustomerEntity
{
    public int Id { get; set; }
    public string Name { get; set; } = string.Empty;
    public string Email { get; set; } = string.Empty;
    public List<OrderEntity> Orders { get; set; } = new();
}
