using MediatR;
using VipersEcommerce.Application.Orders.DTOs;
using VipersEcommerce.Domain.Common;

namespace VipersEcommerce.Application.Orders.Commands.ConcludeOrder;

public record ConcludeOrderCommand(OrderDto OrderDto) : IRequest<Result<OrderDto>>;
