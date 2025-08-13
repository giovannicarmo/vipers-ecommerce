using System.Threading.Tasks;
using Microsoft.EntityFrameworkCore;
using VipersECommerceApi.Data;
using VipersECommerceApi.Models;
using VipersECommerceApi.Repositories;
using Xunit;

namespace VipersECommerceApi.UnitTests.Repositories
{
    public class CustomerRepositoryTest
    {
        private ApplicationDbContext GetInMemoryDbContext()
        {
            var options = new DbContextOptionsBuilder<ApplicationDbContext>()
                .UseInMemoryDatabase(databaseName: "TestDb_" + System.Guid.NewGuid())
                .Options;
            return new ApplicationDbContext(options);
        }

        [Fact]
        public async Task CreateAsync_AddsCustomerToDatabase()
        {
            // Arrange
            var context = GetInMemoryDbContext();
            var repository = new CustomerRepository(context);
            var customer = new Customer("John Doe", "john@example.com");

            // Act
            var result = await repository.CreateAsync(customer);

            // Assert
            Assert.NotNull(result);
            Assert.Equal("John Doe", result.Name);
            Assert.Equal("john@example.com", result.Email);
            Assert.Equal(1, await context.Customers.CountAsync());
        }

        [Fact]
        public async Task GetByIdAsync_ReturnsCustomer_WhenExists()
        {
            // Arrange
            var context = GetInMemoryDbContext();
            var customer = new Customer("Jane Doe", "jane@example.com");
            context.Customers.Add(customer);
            await context.SaveChangesAsync();
            var repository = new CustomerRepository(context);

            // Act
            var result = await repository.GetByIdAsync(customer.Id);

            // Assert
            Assert.NotNull(result);
            Assert.Equal("Jane Doe", result.Name);
        }

        [Fact]
        public async Task GetByIdAsync_ReturnsNull_WhenNotExists()
        {
            // Arrange
            var context = GetInMemoryDbContext();
            var repository = new CustomerRepository(context);

            // Act
            var result = await repository.GetByIdAsync(999);

            // Assert
            Assert.Null(result);
        }

        [Fact]
        public async Task GetByEmailAsync_ReturnsCustomer_WhenExists()
        {
            // Arrange
            var context = GetInMemoryDbContext();
            var customer = new Customer("Alice", "alice@example.com");
            context.Customers.Add(customer);
            await context.SaveChangesAsync();
            var repository = new CustomerRepository(context);

            // Act
            var result = await repository.GetByEmailAsync("alice@example.com");

            // Assert
            Assert.NotNull(result);
            Assert.Equal("Alice", result.Name);
        }

        [Fact]
        public async Task GetByEmailAsync_ReturnsNull_WhenNotExists()
        {
            // Arrange
            var context = GetInMemoryDbContext();
            var repository = new CustomerRepository(context);

            // Act
            var result = await repository.GetByEmailAsync("notfound@example.com");

            // Assert
            Assert.Null(result);
        }
    }
}