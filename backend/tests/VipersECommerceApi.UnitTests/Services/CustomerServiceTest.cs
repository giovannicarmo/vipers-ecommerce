using System.Threading.Tasks;
using AutoMapper;
using Microsoft.Extensions.Logging;
using Moq;
using VipersECommerceApi.Exceptions;
using VipersECommerceApi.Models;
using VipersECommerceApi.Models.DTOs;
using VipersECommerceApi.Repositories;
using Xunit;

namespace VipersECommerceApi.Services
{
    public class CustomerServiceTest
    {
        private readonly Mock<ILogger<CustomerService>> _loggerMock;
        private readonly Mock<IMapper> _mapperMock;
        private readonly Mock<ICustomerRepository> _customerRepositoryMock;
        private readonly CustomerService _service;

        public CustomerServiceTest()
        {
            _loggerMock = new Mock<ILogger<CustomerService>>();
            _mapperMock = new Mock<IMapper>();
            _customerRepositoryMock = new Mock<ICustomerRepository>();
            _service = new CustomerService(
                _loggerMock.Object,
                _mapperMock.Object,
                _customerRepositoryMock.Object
            );
        }

        [Fact]
        public async Task GetByIdAsync_ReturnsCustomer()
        {
            var customer = new Customer("Test User", "test@email.com");
            _customerRepositoryMock.Setup(r => r.GetByIdAsync(1)).ReturnsAsync(customer);

            var result = await _service.GetByIdAsync(1);

            Assert.Equal(customer, result);
        }

        [Fact]
        public async Task GetDtoByIdAsync_ReturnsCustomerDto()
        {
            var customer = new Customer("Test User", "test@email.com");
            var customerDto = new CustomerDto { Name = "Test User", Email = "test@email.com" };
            _customerRepositoryMock.Setup(r => r.GetByIdAsync(1)).ReturnsAsync(customer);
            _mapperMock.Setup(m => m.Map<CustomerDto>(customer)).Returns(customerDto);

            var result = await _service.GetDtoByIdAsync(1);

            Assert.Equal(customerDto, result);
        }

        [Fact]
        public async Task LoginOrRegisterAsync_ExistingCustomerWithCorrectName_ReturnsDto()
        {
            var customer = new Customer("Test User", "test@email.com");
            var customerDto = new CustomerDto { Name = "Test User", Email = "test@email.com" };
            _customerRepositoryMock.Setup(r => r.GetByEmailAsync(customerDto.Email)).ReturnsAsync(customer);
            _mapperMock.Setup(m => m.Map<CustomerDto>(customer)).Returns(customerDto);

            var result = await _service.LoginOrRegisterAsync(customerDto);

            Assert.Equal(customerDto, result);
        }

        [Fact]
        public async Task LoginOrRegisterAsync_ExistingCustomerWithWrongName_ThrowsBusinessException()
        {
            var customer = new Customer("Test User", "test@email.com");
            var customerDto = new CustomerDto { Name = "Wrong Name", Email = "test@email.com" };
            _customerRepositoryMock.Setup(r => r.GetByEmailAsync(customerDto.Email)).ReturnsAsync(customer);

            await Assert.ThrowsAsync<BusinessException>(() => _service.LoginOrRegisterAsync(customerDto));
        }

        [Fact]
        public async Task LoginOrRegisterAsync_NewCustomer_RegistersAndReturnsDto()
        {
            var customerDto = new CustomerDto { Name = "New User", Email = "new@email.com" };
            var customer = new Customer("New User", "new@email.com");
            _customerRepositoryMock.Setup(r => r.GetByEmailAsync(customerDto.Email)).ReturnsAsync((Customer?)null);
            _customerRepositoryMock.Setup(r => r.CreateAsync(It.IsAny<Customer>())).ReturnsAsync(customer);
            _mapperMock.Setup(m => m.Map<CustomerDto>(customer)).Returns(customerDto);

            var result = await _service.LoginOrRegisterAsync(customerDto);

            Assert.Equal(customerDto, result);
        }
    }
}