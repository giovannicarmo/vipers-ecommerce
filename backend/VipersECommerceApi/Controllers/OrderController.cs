using Microsoft.AspNetCore.Mvc;
using VipersECommerceApi.Exceptions;
using VipersECommerceApi.Models.DTOs;
using VipersECommerceApi.Services;

namespace VipersECommerceApi.Controllers;

[Route("api/[controller]")]
[ApiController]
public class OrderController : ControllerBase
{

    private readonly IOrderService _orderService;

    public OrderController(IOrderService orderService)
    {
        _orderService = orderService;
    }

    [HttpPost("conclude")]
    public async Task<ActionResult<OrderDto>> ConcludeAsync([FromBody] OrderDto order)
    {
        try
        {
            return await _orderService.ConcludeAsync(order);
        }
        catch (BusinessException e)
        {
            return StatusCode(StatusCodes.Status401Unauthorized, e.Message);
        }
        catch (ValidationException e)
        {
            return StatusCode(StatusCodes.Status422UnprocessableEntity, e.Message);
        }
        catch (Exception e)
        {
            return StatusCode(StatusCodes.Status500InternalServerError, e.Message);
        }
    }

    [HttpGet("customer/{customerId}")]
    public async Task<ActionResult<IEnumerable<OrderDto>>> GetByCustomerIdAsync(int customerId)
    {
        try
        {
            var orders = await _orderService.GetByCustomerIdAsync(customerId);
            return Ok(orders);
        }
        catch (Exception e)
        {
            return StatusCode(StatusCodes.Status500InternalServerError, e.Message);
        }
    }
}