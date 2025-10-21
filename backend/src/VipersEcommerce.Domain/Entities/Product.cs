using VipersEcommerce.Domain.Common;

namespace VipersEcommerce.Domain.Entities;

public sealed class Product : IEntity
{
    public int Id { get; private set; }
    public string Title { get; private set; } = string.Empty;
    public decimal Price { get; private set; }
    public string Description { get; private set; } = string.Empty;

    private Product(int id, string title, decimal price, string description)
    {
        Id = id;
        Title = title;
        Price = price;
        Description = description;
    }

    public static Product Create(string title, decimal price, string description)
    {
        return new Product(0, title, price, description);
    }

    public static Product Restore(int id, string title, decimal price, string description)
    {
        return new Product(id, title, price, description);
    }
}
