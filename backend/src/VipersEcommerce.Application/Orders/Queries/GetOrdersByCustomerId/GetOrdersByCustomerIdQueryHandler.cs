using AutoMapper;
using MediatR;
using VipersEcommerce.Application.Orders.DTOs;
using VipersEcommerce.Domain.Common;
using VipersEcommerce.Domain.Repositories;

namespace VipersEcommerce.Application.Orders.Queries.GetOrdersByCustomerId;

public class GetOrdersByCustomerIdQueryHandler : IRequestHandler<GetOrdersByCustomerIdQuery, Result<IEnumerable<OrderDto>>>
{
    private readonly IOrderRepository _orderRepository;
    private readonly IMapper _mapper;

    public GetOrdersByCustomerIdQueryHandler(IOrderRepository orderRepository, IMapper mapper)
    {
        _orderRepository = orderRepository;
        _mapper = mapper;
    }

    public async Task<Result<IEnumerable<OrderDto>>> Handle(GetOrdersByCustomerIdQuery request, CancellationToken cancellationToken)
    {
        var orders = await _orderRepository.GetAllByCustomerIdAsync(request.CustomerId);
        var orderDtos = _mapper.Map<IEnumerable<OrderDto>>(orders);

        return Result<IEnumerable<OrderDto>>.Success(orderDtos);
    }
}
