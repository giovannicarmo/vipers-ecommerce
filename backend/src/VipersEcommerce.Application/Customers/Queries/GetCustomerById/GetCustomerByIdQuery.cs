using MediatR;
using VipersEcommerce.Application.Customers.DTOs;
using VipersEcommerce.Domain.Common;

namespace VipersEcommerce.Application.Customers.Queries.GetCustomerById;

public record GetCustomerByIdQuery(int Id) : IRequest<Result<CustomerDto>>;
