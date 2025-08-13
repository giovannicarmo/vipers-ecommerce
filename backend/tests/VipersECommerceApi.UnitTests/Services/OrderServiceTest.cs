using System;
using System.Collections.Generic;
using System.Linq;
using System.Threading.Tasks;
using AutoMapper;
using Microsoft.EntityFrameworkCore;
using Microsoft.Extensions.Logging;
using Moq;
using VipersECommerceApi.Exceptions;
using VipersECommerceApi.Models;
using VipersECommerceApi.Models.DTOs;
using VipersECommerceApi.Repositories;
using VipersECommerceApi.Services;
using Xunit;

namespace VipersECommerceApi.UnitTests.Services
{
    public class OrderServiceTest
    {
        private readonly Mock<ILogger<OrderService>> _loggerMock = new();
        private readonly Mock<IMapper> _mapperMock = new();
        private readonly Mock<IOrderRepository> _orderRepoMock = new();
        private readonly Mock<ICustomerService> _customerServiceMock = new();
        private readonly Mock<IProductService> _productServiceMock = new();
        private readonly Mock<DbContext> _dbContextMock = new();
        private readonly Mock<Microsoft.EntityFrameworkCore.Storage.IDbContextTransaction> _transactionMock = new();

        private OrderService CreateService()
        {
            var dbFacadeMock = new Mock<Microsoft.EntityFrameworkCore.Infrastructure.DatabaseFacade>(_dbContextMock.Object);
            dbFacadeMock.Setup(f => f.BeginTransactionAsync(default))
                .ReturnsAsync(_transactionMock.Object);

            _dbContextMock.SetupGet(c => c.Database).Returns(dbFacadeMock.Object);

            return new OrderService(
                _loggerMock.Object,
                _mapperMock.Object,
                _orderRepoMock.Object,
                _customerServiceMock.Object,
                _productServiceMock.Object,
                _dbContextMock.Object
            );
        }

        [Fact]
        public async Task GetByCustomerIdAsync_ReturnsMappedDtos()
        {
            // Arrange
            var customerId = 1;
            var customer = new Customer("Test", "test@example.com") { Id = customerId };
            _customerServiceMock.Setup(s => s.GetByIdAsync(customerId))
                .ReturnsAsync(customer);

            var product = new Product { Id = 2, Title = "Test Product", Price = 9.99m };
            var orderProducts = new List<OrderProduct> { new OrderProduct { Product = product, ProductId = product.Id, Quantity = 3 } };

            var orders = new List<Order> { new Order(customer, orderProducts) };
            var orderDtos = new List<OrderDto> { new OrderDto() };

            _orderRepoMock.Setup(r => r.GetAllByCustomerIdAsync(customer.Id))
                .ReturnsAsync(orders);
            _mapperMock.Setup(m => m.Map<IEnumerable<OrderDto>>(orders))
                .Returns(orderDtos);

            var service = CreateService();

            // Act
            var result = await service.GetByCustomerIdAsync(customer.Id);

            // Assert
            Assert.Equal(orderDtos, result);
        }

        [Fact]
        public async Task ConcludeAsync_CustomerNotFound_ThrowsBusinessException()
        {
            // Arrange
            var dto = new OrderDto { CustomerId = 1, OrderProducts = new List<OrderProductDto>() };
            _customerServiceMock.Setup(s => s.GetByIdAsync(dto.CustomerId))
                .ReturnsAsync((Customer)null);

            var service = CreateService();

            // Act & Assert
            await Assert.ThrowsAsync<BusinessException>(() => service.ConcludeAsync(dto));
            _transactionMock.Verify(t => t.RollbackAsync(default), Times.Once);
        }

        [Fact]
        public async Task ConcludeAsync_SuccessfulOrder_ReturnsMappedOrderDto()
        {
            // Arrange
            var customer = new Customer("Test", "test@example.com") { Id = 1 };
            var product = new Product { Id = 2, Title = "Test Product", Price = 9.99m };
            var orderProductDto = new OrderProductDto { Product = new ProductDto { Id = 2, Title = "Test Product", Price = 9.99m }, Quantity = 3 };
            var dto = new OrderDto
            {
                CustomerId = 1,
                OrderProducts = new List<OrderProductDto> { orderProductDto }
            };
            var products = new List<Product> { product };
            var orderProducts = new List<OrderProduct> { new OrderProduct { Product = product, ProductId = product.Id, Quantity = 3 } };
            var order = new Order(customer, orderProducts);
            var mappedOrderDto = new OrderDto();

            _customerServiceMock.Setup(s => s.GetByIdAsync(dto.CustomerId))
                .ReturnsAsync(customer);
            _productServiceMock.Setup(s => s.GetAllAndCreateNewOnes(It.IsAny<List<ProductDto>>()))
                .ReturnsAsync(products);
            _orderRepoMock.Setup(r => r.CreateAsync(It.IsAny<Order>()))
                .Returns((Order o) =>
                {
                    o.Id = 123;
                    return Task.FromResult(o);
                });
            _mapperMock.Setup(m => m.Map<OrderDto>(It.IsAny<Order>()))
                .Returns(mappedOrderDto);

            var service = CreateService();

            // Act
            var result = await service.ConcludeAsync(dto);

            // Assert
            Assert.Equal(mappedOrderDto, result);
            _transactionMock.Verify(t => t.CommitAsync(default), Times.Once);
        }

        [Fact]
        public async Task ConcludeAsync_ExceptionDuringOrder_RollsBackTransaction()
        {
            // Arrange
            var customer = new Customer("Test", "test@example.com") { Id = 1 };
            var orderProductDto = new OrderProductDto { Product = new ProductDto { Id = 2 }, Quantity = 3 };
            var dto = new OrderDto
            {
                CustomerId = 1,
                OrderProducts = new List<OrderProductDto> { orderProductDto }
            };

            _customerServiceMock.Setup(s => s.GetByIdAsync(dto.CustomerId))
                .ReturnsAsync(customer);
            _productServiceMock.Setup(s => s.GetAllAndCreateNewOnes(It.IsAny<List<ProductDto>>()))
                .ThrowsAsync(new Exception("Test exception"));

            var service = CreateService();

            // Act & Assert
            await Assert.ThrowsAsync<Exception>(() => service.ConcludeAsync(dto));
            _transactionMock.Verify(t => t.RollbackAsync(default), Times.Once);
        }
    }
}