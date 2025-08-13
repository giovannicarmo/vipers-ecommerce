using System;
using System.Collections.Generic;
using VipersECommerceApi.Models;
using VipersECommerceApi.Exceptions;
using Xunit;

namespace VipersECommerceApi.UnitTests.Domain
{
    public class CustomerTest
    {
        [Fact]
        public void Constructor_ValidParameters_ShouldCreateCustomer()
        {
            // Arrange
            var name = "John Doe";
            var email = "john.doe@example.com";

            // Act
            var customer = new Customer(name, email);

            // Assert
            Assert.Equal(name, customer.Name);
            Assert.Equal(email, customer.Email);
            Assert.NotNull(customer.Orders);
            Assert.Empty(customer.Orders);
        }

        [Theory]
        [InlineData(null, "john.doe@example.com")]
        [InlineData("", "john.doe@example.com")]
        [InlineData("Jo", "john.doe@example.com")]
        public void Constructor_InvalidName_ShouldThrowValidationException(string name, string email)
        {
            // Act & Assert
            Assert.Throws<ValidationException>(() => new Customer(name, email));
        }

        [Theory]
        [InlineData("John Doe", null)]
        [InlineData("John Doe", "")]
        [InlineData("John Doe", "invalid-email")]
        public void Constructor_InvalidEmail_ShouldThrowValidationException(string name, string email)
        {
            // Act & Assert
            Assert.Throws<ValidationException>(() => new Customer(name, email));
        }
    }
}