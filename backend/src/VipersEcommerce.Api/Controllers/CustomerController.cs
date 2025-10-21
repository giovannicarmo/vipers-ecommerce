using Microsoft.AspNetCore.Mvc;
using VipersEcommerce.Application.Customers.Commands.LoginOrRegisterCustomer;
using VipersEcommerce.Application.Customers.DTOs;

namespace VipersEcommerce.Api.Controllers;

public class CustomerController : ApiController
{
    /// <summary>
    /// Login or register a customer
    /// </summary>
    /// <param name="request">Customer login/register data</param>
    /// <returns>Customer information</returns>
    [HttpPost("login")]
    [ProducesResponseType(typeof(CustomerDto), StatusCodes.Status200OK)]
    [ProducesResponseType(StatusCodes.Status401Unauthorized)]
    [ProducesResponseType(StatusCodes.Status422UnprocessableEntity)]
    public async Task<ActionResult<CustomerDto>> LoginOrRegister([FromBody] LoginOrRegisterCustomerCommand request)
    {
        var result = await Mediator.Send(request);
        return HandleResult(result);
    }
}
