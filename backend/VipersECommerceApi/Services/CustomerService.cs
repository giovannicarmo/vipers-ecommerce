using AutoMapper;
using VipersECommerceApi.Exceptions;
using VipersECommerceApi.Models;
using VipersECommerceApi.Models.DTOs;
using VipersECommerceApi.Repositories;

namespace VipersECommerceApi.Services;

public class CustomerService : ICustomerService
{
    private readonly ILogger<CustomerService> _logger;
    private readonly IMapper _mapper;
    private readonly ICustomerRepository _customerRepository;

    public CustomerService
    (
        ILogger<CustomerService> logger,
        IMapper mapper,
        ICustomerRepository customerRepository
    )
    {
        _logger = logger;
        _mapper = mapper;
        _customerRepository = customerRepository;
    }

    public async Task<Customer?> GetByIdAsync(int id)
    {
        return await _customerRepository.GetByIdAsync(id);
    }

    public async Task<CustomerDto> GetDtoByIdAsync(int id)
    {
        var customer = await _customerRepository.GetByIdAsync(id);
        return _mapper.Map<CustomerDto>(customer);
    }

    public async Task<CustomerDto> LoginOrRegisterAsync(CustomerDto customerDto)
    {
        _logger.LogInformation("Attempting to login or register user with email: {0}.", customerDto.Email);
        var existingCustomer = await GetByEmailAsync(customerDto.Email);

        if (existingCustomer != null)
        {
            if (!existingCustomer.Name.Equals(customerDto.Name))
                throw new BusinessException("User name is incorrect.");
        }
        else
        {
            _logger.LogInformation("User not found. Attempting to register.");
            existingCustomer = await RegisterAsync(customerDto);
        }

        _logger.LogInformation("User {0} successfully logged in or registered.", customerDto.Email);
        return _mapper.Map<CustomerDto>(existingCustomer);
    }

    private async Task<Customer> RegisterAsync(CustomerDto dto)
    {
        try
        {
            _logger.LogInformation("Attempting to register user with email: {Email}.", dto.Email);
            return await _customerRepository.CreateAsync(new Customer(dto.Name, dto.Email));
        }
        catch (Exception e)
        {
            _logger.LogError("Error registering user with email: {Email} \n Cause: {ErrorMessage}", dto.Email, e);
            throw;
        }
    }

    private async Task<Customer?> GetByEmailAsync(string email) => await _customerRepository.GetByEmailAsync(email);
}