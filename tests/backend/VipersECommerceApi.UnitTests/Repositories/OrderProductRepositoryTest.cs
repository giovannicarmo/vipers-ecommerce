using System.Collections.Generic;
using System.Linq;
using System.Threading.Tasks;
using Microsoft.EntityFrameworkCore;
using VipersECommerceApi.Data;
using VipersECommerceApi.Models;
using VipersECommerceApi.Repositories;
using Xunit;

namespace VipersECommerceApi.UnitTests.Repositories
{
    public class OrderProductRepositoryTest
    {
        private ApplicationDbContext GetInMemoryDbContext()
        {
            var options = new DbContextOptionsBuilder<ApplicationDbContext>()
                .UseInMemoryDatabase(databaseName: "OrderProductTestDb")
                .Options;
            return new ApplicationDbContext(options);
        }

        [Fact]
        public async Task CreateAsync_AddsOrderProductToContext()
        {
            // Arrange
            var context = GetInMemoryDbContext();
            var repository = new OrderProductRepository(context);
            var orderProduct = new OrderProduct { OrderId = 1, ProductId = 2, Quantity = 3 };

            // Act
            await repository.CreateAsync(orderProduct);
            await repository.SaveChangesAsync();

            // Assert
            var op = await context.OrderProducts.FirstOrDefaultAsync();
            Assert.NotNull(op);
            Assert.Equal(1, op.OrderId);
            Assert.Equal(2, op.ProductId);
            Assert.Equal(3, op.Quantity);
        }

        [Fact]
        public async Task GetByOrderIdAsync_ReturnsOrderProductsWithProduct()
        {
            // Arrange
            var context = GetInMemoryDbContext();
            var product = new Product { Id = 10, Title = "Test Product", Price = 100.0m, Description = "Test Description" };
            var orderProduct = new OrderProduct { OrderId = 5, ProductId = 10, Quantity = 1, Product = product };
            context.Products.Add(product);
            context.OrderProducts.Add(orderProduct);
            await context.SaveChangesAsync();

            var repository = new OrderProductRepository(context);

            // Act
            var result = await repository.GetByOrderIdAsync(5);

            // Assert
            Assert.Single(result);
            Assert.Equal(10, result.First().ProductId);
            Assert.NotNull(result.First().Product);
            Assert.Equal("Test Product", result.First().Product.Title);
        }
    }
}