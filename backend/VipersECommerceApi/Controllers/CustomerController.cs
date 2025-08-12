using Microsoft.AspNetCore.Http.HttpResults;
using Microsoft.AspNetCore.Mvc;
using VipersECommerceApi.Exceptions;
using VipersECommerceApi.Models.DTOs;
using VipersECommerceApi.Services;

namespace VipersECommerceApi.Controllers;

[Route("api/[controller]")]
[ApiController]
public class CustomerController : ControllerBase
{
    private readonly ICustomerService _customerService;

    public CustomerController(ICustomerService customerService)
    {
        _customerService = customerService;
    }

    [HttpPost("login")]
    public async Task<ActionResult<CustomerDto>> LoginOrRegisterAsync([FromBody] CustomerDto customer)
    {
        try
        {
            return await _customerService.LoginOrRegisterAsync(customer);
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
}