using FluentValidation;
using System.Text.RegularExpressions;

namespace VipersEcommerce.Application.Customers.Commands.LoginOrRegisterCustomer;

public partial class LoginOrRegisterCustomerCommandValidator : AbstractValidator<LoginOrRegisterCustomerCommand>
{
    private static readonly Regex NameRegex = MyRegex();
    private static readonly Regex EmailRegex = MyRegex1();

    public LoginOrRegisterCustomerCommandValidator()
    {
        RuleFor(x => x.Name)
            .NotEmpty().WithMessage("Name is required")
            .MinimumLength(3).WithMessage("Name must be at least 3 characters")
            .Must(name => NameRegex.IsMatch(name)).WithMessage("Name must contain only letters and spaces");

        RuleFor(x => x.Email)
            .NotEmpty().WithMessage("Email is required")
            .Must(email => EmailRegex.IsMatch(email)).WithMessage("Invalid email format");
    }

    [GeneratedRegex(@"^[a-zA-Z ]+$")]
    private static partial Regex MyRegex();
    
    [GeneratedRegex(@"^([a-zA-Z0-9_\-\.]+)@((\[[0-9]{1,3}\.[0-9]{1,3}\.[0-9]{1,3}\.)|(([a-zA-Z0-9\-]+\.)+))([a-zA-Z]{2,4}|[0-9]{1,3})(\]?)$")]
    private static partial Regex MyRegex1();
}
