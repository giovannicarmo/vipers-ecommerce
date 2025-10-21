using MediatR;
using VipersEcommerce.Application.Customers.DTOs;
using VipersEcommerce.Domain.Common;

namespace VipersEcommerce.Application.Customers.Commands.LoginOrRegisterCustomer;

public record LoginOrRegisterCustomerCommand(string Name, string Email) : IRequest<Result<CustomerDto>>;
