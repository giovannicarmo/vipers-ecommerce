using System.ComponentModel.DataAnnotations;

namespace VipersECommerceApi.Models;

public class Order
{
    protected Order() { }

    public Order(Customer customer, List<OrderProduct> orderProducts)
    {
        Validate(customer, orderProducts);

        CustomerId = customer.Id;
        CreatedAt = DateTime.UtcNow;
        Customer = customer;
        OrderProducts = orderProducts;
        TotalAmount = CalculateTotalAmount();
    }

    public int Id { get; set; }
    public int CustomerId { get; private set; }
    public DateTime CreatedAt { get; private set; }
    public Customer Customer { get; private set; }
    public List<OrderProduct> OrderProducts { get; private set; }
    public decimal TotalAmount { get; private set; }

    private static void Validate(Customer customer, List<OrderProduct> orderProducts)
    {
        if (customer == null)
            throw new ValidationException("Order must have a customer.");

        if (orderProducts == null || !orderProducts.Any())
            throw new ValidationException("Order must have at least one product.");
    }

    private decimal CalculateTotalAmount() => OrderProducts.Sum(op => op.Product.Price * op.Quantity);
}