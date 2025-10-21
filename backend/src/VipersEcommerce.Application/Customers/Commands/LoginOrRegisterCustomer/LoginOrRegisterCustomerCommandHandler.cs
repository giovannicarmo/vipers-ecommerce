using AutoMapper;
using MediatR;
using Microsoft.Extensions.Logging;
using VipersEcommerce.Application.Customers.DTOs;
using VipersEcommerce.Domain.Common;
using VipersEcommerce.Domain.Entities;
using VipersEcommerce.Domain.Repositories;

namespace VipersEcommerce.Application.Customers.Commands.LoginOrRegisterCustomer;

public class LoginOrRegisterCustomerCommandHandler : IRequestHandler<LoginOrRegisterCustomerCommand, Result<CustomerDto>>
{
    private readonly ICustomerRepository _customerRepository;
    private readonly IMapper _mapper;
    private readonly ILogger<LoginOrRegisterCustomerCommandHandler> _logger;

    public LoginOrRegisterCustomerCommandHandler(
        ICustomerRepository customerRepository,
        IMapper mapper,
        ILogger<LoginOrRegisterCustomerCommandHandler> logger)
    {
        _customerRepository = customerRepository;
        _mapper = mapper;
        _logger = logger;
    }

    public async Task<Result<CustomerDto>> Handle(LoginOrRegisterCustomerCommand request, CancellationToken cancellationToken)
    {
        try
        {
            _logger.LogInformation("Attempting to login or register user with email: {Email}", request.Email);

            var existingCustomer = await _customerRepository.GetByEmailAsync(request.Email);

            if (existingCustomer != null)
            {
                if (!existingCustomer.Name.Equals(request.Name, StringComparison.OrdinalIgnoreCase))
                {
                    return Result<CustomerDto>.Failure("User name is incorrect", ResultErrorType.Business);
                }

                _logger.LogInformation("User {Email} successfully logged in", request.Email);
                return Result<CustomerDto>.Success(_mapper.Map<CustomerDto>(existingCustomer));
            }

            // Register new customer
            _logger.LogInformation("User not found. Attempting to register");
            var newCustomer = Customer.Create(request.Name, request.Email);
            var createdCustomer = await _customerRepository.CreateAsync(newCustomer);

            _logger.LogInformation("User {Email} successfully registered", request.Email);
            return Result<CustomerDto>.Success(_mapper.Map<CustomerDto>(createdCustomer));
        }
        catch (Domain.Exceptions.ValidationException ex)
        {
            _logger.LogWarning(ex, "Validation error for user {Email}", request.Email);
            return Result<CustomerDto>.Failure(ex.Message, ResultErrorType.Validation);
        }
        catch (Exception ex)
        {
            _logger.LogError(ex, "Error processing login/register for user {Email}", request.Email);
            return Result<CustomerDto>.Failure("An error occurred while processing the request", ResultErrorType.Business);
        }
    }
}
