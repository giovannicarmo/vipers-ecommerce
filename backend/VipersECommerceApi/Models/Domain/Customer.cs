using VipersECommerceApi.Exceptions;
using VipersECommerceApi.Extensions;

namespace VipersECommerceApi.Models;

public class Customer
{

    protected Customer() { }

    public Customer(string name, string email)
    {
        Validate(name, email);

        Name = name;
        Email = email;
    }

    public int Id { get; set; }
    public string Name { get; private set; }
    public string Email { get; private set; }
    public List<Order> Orders { get; set; } = new();

    private static void Validate(string name, string email)
    {
        if (string.IsNullOrEmpty(name) || name.Length < 3 || !name.IsAnValidName())
        {
            throw new ValidationException("Invalid name");
        }

        if (string.IsNullOrEmpty(email) || !email.IsAnValidEmail())
        {
            throw new ValidationException("Invalid email");
        }
    }
}