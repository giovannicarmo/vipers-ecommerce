using System.Text.RegularExpressions;
using VipersEcommerce.Domain.Common;
using VipersEcommerce.Domain.Exceptions;

namespace VipersEcommerce.Domain.Entities;

public sealed partial class Customer : IEntity
{
    private static readonly Regex NameRegex = MyRegex();
    private static readonly Regex EmailRegex = MyRegex1();

    public int Id { get; private set; }
    public string Name { get; private set; } = string.Empty;
    public string Email { get; private set; } = string.Empty;

    private Customer(int id, string name, string email)
    {
        Id = id;
        Name = name;
        Email = email;
    }

    public static Customer Create(string name, string email)
    {
        Validate(name, email);
        return new Customer(0, name, email);
    }

    public static Customer Restore(int id, string name, string email)
    {
        return new Customer(id, name, email);
    }

    private static void Validate(string name, string email)
    {
        if (string.IsNullOrWhiteSpace(name) || name.Length < 3 || !NameRegex.IsMatch(name))
        {
            throw new ValidationException("Invalid name");
        }

        if (string.IsNullOrWhiteSpace(email) || !EmailRegex.IsMatch(email))
        {
            throw new ValidationException("Invalid email");
        }
    }

    [GeneratedRegex(@"^[a-zA-Z ]+$")]
    private static partial Regex MyRegex();
    
    [GeneratedRegex(@"^([a-zA-Z0-9_\-\.]+)@((\[[0-9]{1,3}\.[0-9]{1,3}\.[0-9]{1,3}\.)|(([a-zA-Z0-9\-]+\.)+))([a-zA-Z]{2,4}|[0-9]{1,3})(\]?)$")]
    private static partial Regex MyRegex1();
}
