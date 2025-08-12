using Microsoft.AspNetCore.Mvc;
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
        catch (Exception)
        {

            throw;
        }
    }
}