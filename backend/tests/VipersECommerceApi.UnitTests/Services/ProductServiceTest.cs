using System.Collections.Generic;
using System.Linq;
using System.Threading.Tasks;
using AutoMapper;
using Microsoft.Extensions.Logging;
using Moq;
using VipersECommerceApi.Models;
using VipersECommerceApi.Models.DTOs;
using VipersECommerceApi.Repositories;
using VipersECommerceApi.Services;
using Xunit;

namespace VipersECommerceApi.UnitTests.Services
{
    public class ProductServiceTest
    {
        private readonly Mock<ILogger<ProductService>> _loggerMock;
        private readonly Mock<IMapper> _mapperMock;
        private readonly Mock<IProductRepository> _productRepositoryMock;
        private readonly ProductService _service;

        public ProductServiceTest()
        {
            _loggerMock = new Mock<ILogger<ProductService>>();
            _mapperMock = new Mock<IMapper>();
            _productRepositoryMock = new Mock<IProductRepository>();
            _service = new ProductService(
                _loggerMock.Object,
                _mapperMock.Object,
                _productRepositoryMock.Object
            );
        }

        [Fact]
        public async Task GetAllAndCreateNewOnes_ReturnsAllProducts_WhenSomeExistAndSomeAreNew()
        {
            // Arrange
            var productDtos = new List<ProductDto>
            {
                new ProductDto { Id = 1, Title = "Existing" },
                new ProductDto { Id = 2, Title = "New" }
            };

            var existingProducts = new List<Product>
            {
                new Product { Id = 1, Title = "Existing" }
            };

            var newProduct = new Product { Id = 2, Title = "New" };

            _productRepositoryMock
                .Setup(r => r.GetAllByIdsAsync(It.IsAny<IEnumerable<int>>()))
                .ReturnsAsync(existingProducts);

            _mapperMock
                .Setup(m => m.Map<Product>(It.Is<ProductDto>(dto => dto.Id == 2)))
                .Returns(newProduct);

            _productRepositoryMock
                .Setup(r => r.CreateManyAsync(It.IsAny<IEnumerable<Product>>()))
                .Returns(Task.FromResult<IEnumerable<Product>>(new List<Product>()));

            // Act
            var result = await _service.GetAllAndCreateNewOnes(productDtos);

            // Assert
            Assert.Equal(2, result.Count);
            Assert.Contains(result, p => p.Id == 1);
            Assert.Contains(result, p => p.Id == 2);
            _productRepositoryMock.Verify(r => r.CreateManyAsync(It.Is<IEnumerable<Product>>(prods => prods.Any(p => p.Id == 2))), Times.Once);
        }

        [Fact]
        public async Task GetAllAndCreateNewOnes_DoesNotCreate_WhenAllExist()
        {
            // Arrange
            var productDtos = new List<ProductDto>
            {
                new ProductDto { Id = 1, Title = "Existing" }
            };

            var existingProducts = new List<Product>
            {
                new Product { Id = 1, Title = "Existing" }
            };

            _productRepositoryMock
                .Setup(r => r.GetAllByIdsAsync(It.IsAny<IEnumerable<int>>()))
                .ReturnsAsync(existingProducts);

            // Act
            var result = await _service.GetAllAndCreateNewOnes(productDtos);

            // Assert
            Assert.Single(result);
            Assert.Equal(1, result[0].Id);
            _productRepositoryMock.Verify(r => r.CreateManyAsync(It.IsAny<IEnumerable<Product>>()), Times.Never);
        }

        [Fact]
        public async Task GetAllAndCreateNewOnes_CreatesAll_WhenNoneExist()
        {
            // Arrange
            var productDtos = new List<ProductDto>
            {
                new ProductDto { Id = 1, Title = "New1" },
                new ProductDto { Id = 2, Title = "New2" }
            };

            var newProducts = new List<Product>
            {
                new Product { Id = 1, Title = "New1" },
                new Product { Id = 2, Title = "New2" }
            };

            _productRepositoryMock
                .Setup(r => r.GetAllByIdsAsync(It.IsAny<IEnumerable<int>>()))
                .ReturnsAsync(new List<Product>());

            _mapperMock
                .Setup(m => m.Map<Product>(It.Is<ProductDto>(dto => dto.Id == 1)))
                .Returns(newProducts[0]);
            _mapperMock
                .Setup(m => m.Map<Product>(It.Is<ProductDto>(dto => dto.Id == 2)))
                .Returns(newProducts[1]);

            _productRepositoryMock
                .Setup(r => r.CreateManyAsync(It.IsAny<IEnumerable<Product>>()))
                .Returns(Task.FromResult<IEnumerable<Product>>(newProducts));

            // Act
            var result = await _service.GetAllAndCreateNewOnes(productDtos);

            // Assert
            Assert.Equal(2, result.Count);
            _productRepositoryMock.Verify(r => r.CreateManyAsync(It.Is<IEnumerable<Product>>(prods => prods.Count() == 2)), Times.Once);
        }
    }
}