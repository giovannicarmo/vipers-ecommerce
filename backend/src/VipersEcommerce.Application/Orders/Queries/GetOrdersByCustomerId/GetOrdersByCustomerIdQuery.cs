using MediatR;
using VipersEcommerce.Application.Orders.DTOs;
using VipersEcommerce.Domain.Common;

namespace VipersEcommerce.Application.Orders.Queries.GetOrdersByCustomerId;

public record GetOrdersByCustomerIdQuery(int CustomerId) : IRequest<Result<IEnumerable<OrderDto>>>;
