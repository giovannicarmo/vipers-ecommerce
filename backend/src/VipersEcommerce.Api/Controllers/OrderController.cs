using Microsoft.AspNetCore.Mvc;
using VipersEcommerce.Application.Orders.Commands.ConcludeOrder;
using VipersEcommerce.Application.Orders.DTOs;
using VipersEcommerce.Application.Orders.Queries.GetOrdersByCustomerId;

namespace VipersEcommerce.Api.Controllers;

public class OrderController : ApiController
{
    /// <summary>
    /// Conclude/Create a new order
    /// </summary>
    /// <param name="orderDto">Order data</param>
    /// <returns>Created order</returns>
    [HttpPost("conclude")]
    [ProducesResponseType(typeof(OrderDto), StatusCodes.Status200OK)]
    [ProducesResponseType(StatusCodes.Status401Unauthorized)]
    [ProducesResponseType(StatusCodes.Status422UnprocessableEntity)]
    public async Task<ActionResult<OrderDto>> Conclude([FromBody] OrderDto orderDto)
    {
        var command = new ConcludeOrderCommand(orderDto);
        var result = await Mediator.Send(command);
        return HandleResult(result);
    }

    /// <summary>
    /// Get all orders for a customer
    /// </summary>
    /// <param name="customerId">Customer ID</param>
    /// <returns>List of orders</returns>
    [HttpGet("customer/{customerId}")]
    [ProducesResponseType(typeof(IEnumerable<OrderDto>), StatusCodes.Status200OK)]
    [ProducesResponseType(StatusCodes.Status404NotFound)]
    public async Task<ActionResult<IEnumerable<OrderDto>>> GetByCustomerId(int customerId)
    {
        var query = new GetOrdersByCustomerIdQuery(customerId);
        var result = await Mediator.Send(query);
        return HandleResult(result);
    }
}
