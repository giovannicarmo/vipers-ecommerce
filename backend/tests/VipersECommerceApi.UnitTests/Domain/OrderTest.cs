using System;
using System.Collections.Generic;
using System.ComponentModel.DataAnnotations;
using System.Linq;
using VipersECommerceApi.Models;
using Xunit;

namespace VipersECommerceApi.UnitTests.Domain
{
    public class OrderTest
    {
        private Customer CreateCustomer(int id = 1)
        {
            return new Customer("Test Customer", "test@example.com")
            {
                Id = id
            };
        }

        private Product CreateProduct(int id = 1, decimal price = 10.0m)
        {
            return new Product
            {
                Id = id,
                Title = "Test Product",
                Price = price,
                Description = "This is a test product."
            };
        }

        private OrderProduct CreateOrderProduct(int productId = 1, decimal price = 10.0m, int quantity = 2)
        {
            return new OrderProduct
            {
                Product = CreateProduct(productId, price),
                Quantity = quantity
            };
        }

        [Fact]
        public void Constructor_WithValidArguments_CreatesOrderCorrectly()
        {
            // Arrange
            var customer = CreateCustomer();
            var orderProducts = new List<OrderProduct>
            {
                CreateOrderProduct(1, 10.0m, 2),
                CreateOrderProduct(2, 5.0m, 1)
            };

            // Act
            var order = new Order(customer, orderProducts);

            // Assert
            Assert.Equal(customer.Id, order.CustomerId);
            Assert.Equal(customer, order.Customer);
            Assert.Equal(orderProducts, order.OrderProducts);
            Assert.True((DateTime.UtcNow - order.CreatedAt).TotalSeconds < 5);
            Assert.Equal(25.0m, order.TotalAmount);
        }

        [Fact]
        public void Constructor_WithNullCustomer_ThrowsValidationException()
        {
            // Arrange
            List<OrderProduct> orderProducts = new List<OrderProduct> { CreateOrderProduct() };

            // Act & Assert
            Assert.Throws<ValidationException>(() => new Order(null, orderProducts));
        }

        [Fact]
        public void Constructor_WithNullOrderProducts_ThrowsValidationException()
        {
            // Arrange
            var customer = CreateCustomer();

            // Act & Assert
            Assert.Throws<ValidationException>(() => new Order(customer, null));
        }

        [Fact]
        public void Constructor_WithEmptyOrderProducts_ThrowsValidationException()
        {
            // Arrange
            var customer = CreateCustomer();
            var orderProducts = new List<OrderProduct>();

            // Act & Assert
            Assert.Throws<ValidationException>(() => new Order(customer, orderProducts));
        }

        [Fact]
        public void TotalAmount_IsSumOfProductPriceTimesQuantity()
        {
            // Arrange
            var customer = CreateCustomer();
            var orderProducts = new List<OrderProduct>
            {
                CreateOrderProduct(1, 20.0m, 1),
                CreateOrderProduct(2, 15.0m, 3)
            };

            // Act
            var order = new Order(customer, orderProducts);

            // Assert
            Assert.Equal(20.0m + 15.0m * 3, order.TotalAmount);
        }
    }
}