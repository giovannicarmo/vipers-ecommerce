using System.Collections.Generic;
using System.Linq;
using System.Threading;
using System.Threading.Tasks;
using Microsoft.EntityFrameworkCore;
using Moq;
using Xunit;
using VipersECommerceApi.Data;
using VipersECommerceApi.Models;
using VipersECommerceApi.Repositories;

namespace VipersECommerceApi.UnitTests.Repositories
{
    public class OrderRepositoryTest
    {
        [Fact]
        public async Task CreateAsync_AddsOrderToContext()
        {
            // Arrange
            var options = new DbContextOptionsBuilder<ApplicationDbContext>()
                .UseInMemoryDatabase(databaseName: "OrderTestDb_Create")
                .Options;

            using var context = new ApplicationDbContext(options);
            var repo = new OrderRepository(context);

            var customer = new Customer("Test Customer", "test@example.com") { Id = 30 };
            var product = new Product { Id = 10, Title = "Test Product", Price = 100.0m, Description = "Test Description" };
            var orderProduct = new OrderProduct { OrderId = 5, ProductId = 10, Quantity = 1, Product = product };

            var order = new Order(customer, new List<OrderProduct> { orderProduct });

            // Act
            var result = await repo.CreateAsync(order);

            // Assert
            Assert.Single(context.Orders);
            Assert.Equal(order, result);
        }

        [Fact]
        public async Task GetAllByCustomerIdAsync_ReturnsOrdersWithProducts()
        {
            // Arrange
            var options = new DbContextOptionsBuilder<ApplicationDbContext>()
                .UseInMemoryDatabase(databaseName: "OrderTestDb_GetAllByCustomerId")
                .Options;

            using var context = new ApplicationDbContext(options);

            var customer = new Customer("Test Customer", "test@example.com") { Id = 1 };
            var product = new Product { Id = 10, Title = "Test Product", Price = 100.0m, Description = "Test Description" };
            var orderProduct = new OrderProduct { OrderId = 1, ProductId = 10, Quantity = 2, Product = product };
            var order = new Order(customer, new List<OrderProduct> { orderProduct }) { Id = 1 };

            context.Customers.Add(customer);
            context.Products.Add(product);
            context.Orders.Add(order);
            context.OrderProducts.Add(orderProduct);
            await context.SaveChangesAsync();

            var repo = new OrderRepository(context);

            // Act
            var result = await repo.GetAllByCustomerIdAsync(customer.Id);

            // Assert
            Assert.Single(result);
            Assert.Equal(order.Id, result.First().Id);
            Assert.Single(result.First().OrderProducts);
            Assert.Equal(product.Id, result.First().OrderProducts.First().ProductId);
        }
    }
}