using FluentValidation;

namespace VipersEcommerce.Application.Orders.Commands.ConcludeOrder;

public class ConcludeOrderCommandValidator : AbstractValidator<ConcludeOrderCommand>
{
    public ConcludeOrderCommandValidator()
    {
        RuleFor(x => x.OrderDto.CustomerId)
            .GreaterThan(0).WithMessage("Customer ID must be greater than 0");

        RuleFor(x => x.OrderDto.OrderProducts)
            .NotEmpty().WithMessage("Order must have at least one product");

        RuleForEach(x => x.OrderDto.OrderProducts).ChildRules(op =>
        {
            op.RuleFor(x => x.Product).NotNull().WithMessage("Product is required");
            op.RuleFor(x => x.Quantity).GreaterThan(0).WithMessage("Quantity must be greater than 0");
        });
    }
}
