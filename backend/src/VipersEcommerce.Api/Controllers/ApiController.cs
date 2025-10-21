using MediatR;
using Microsoft.AspNetCore.Mvc;
using VipersEcommerce.Domain.Common;

namespace VipersEcommerce.Api.Controllers;

[ApiController]
[Route("api/[controller]")]
public abstract class ApiController : ControllerBase
{
    private ISender? _mediator;
    protected ISender Mediator => _mediator ??= HttpContext.RequestServices.GetRequiredService<ISender>();

    protected ActionResult HandleResult<T>(Result<T> result)
    {
        if (result.IsSuccess)
        {
            return Ok(result.Value);
        }

        return result.ErrorType switch
        {
            ResultErrorType.Validation => UnprocessableEntity(result.Error),
            ResultErrorType.NotFound => NotFound(result.Error),
            ResultErrorType.Business => Unauthorized(result.Error),
            ResultErrorType.Conflict => Conflict(result.Error),
            _ => StatusCode(StatusCodes.Status500InternalServerError, result.Error)
        };
    }
}
