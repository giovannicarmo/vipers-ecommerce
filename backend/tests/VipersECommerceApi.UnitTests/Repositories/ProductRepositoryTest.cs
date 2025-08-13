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
    public class ProductRepositoryTest
    {
        private ApplicationDbContext GetInMemoryDbContext()
        {
            var options = new DbContextOptionsBuilder<ApplicationDbContext>()
                .UseInMemoryDatabase(databaseName: "TestDb_" + System.Guid.NewGuid())
                .Options;
            return new ApplicationDbContext(options);
        }

        [Fact]
        public async Task CreateManyAsync_AddsProductsToDatabase()
        {
            // Arrange
            var context = GetInMemoryDbContext();
            var repository = new ProductRepository(context);
            var products = new List<Product>
            {
                new Product { Title = "Product 1", Price = 10.0m, Description = "Description 1" },
                new Product { Title = "Product 2", Price = 20.0m, Description = "Description 2" }
            };

            // Act
            var result = await repository.CreateManyAsync(products);

            // Assert
            Assert.Equal(2, context.Products.Count());
            Assert.All(products, p => Assert.Contains(context.Products, dbP => dbP.Title == p.Title));
            Assert.Equal(products, result);
        }

        [Fact]
        public async Task GetAllByIdsAsync_ReturnsCorrectProducts()
        {
            // Arrange
            var context = GetInMemoryDbContext();
            var products = new List<Product>
            {
                new Product { Title = "Product 1", Price = 10.0m, Description = "Description 1" },
                new Product { Title = "Product 2", Price = 20.0m, Description = "Description 2" },
                new Product { Title = "Product 3", Price = 30.0m, Description = "Description 3" }
            };
            context.Products.AddRange(products);
            await context.SaveChangesAsync();

            var repository = new ProductRepository(context);
            var idsToFetch = products.Take(2).Select(p => p.Id).ToList();

            // Act
            var result = (await repository.GetAllByIdsAsync(idsToFetch)).ToList();

            // Assert
            Assert.Equal(2, result.Count);
            Assert.All(result, p => Assert.Contains(p.Id, idsToFetch));
        }
    }
}