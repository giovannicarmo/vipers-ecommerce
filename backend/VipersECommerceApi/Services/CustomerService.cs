using AutoMapper;
using VipersECommerceApi.Exceptions;
using VipersECommerceApi.Models;
using VipersECommerceApi.Models.DTOs;
using VipersECommerceApi.Repositories.Interfaces;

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

    public Task<CustomerDto> GetByIdAsync(int id)
    {
        var customer = _customerRepository.GetByIdAsync(id);
        return _mapper.Map<Task<CustomerDto>>(customer);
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

        _logger.LogInformation("User {0} uccessfully logged in or registered.", customerDto.Email);
        return _mapper.Map<CustomerDto>(existingCustomer);
    }

    private async Task<Customer> RegisterAsync(CustomerDto dto) => await _customerRepository.CreateAsync(new Customer(dto.Name, dto.Email));

    private async Task<Customer?> GetByEmailAsync(string email) => await _customerRepository.GetByEmailAsync(email);
}