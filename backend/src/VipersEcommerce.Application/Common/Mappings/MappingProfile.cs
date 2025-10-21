using AutoMapper;
using VipersEcommerce.Application.Customers.DTOs;
using VipersEcommerce.Application.Orders.DTOs;
using VipersEcommerce.Application.Products.DTOs;
using VipersEcommerce.Domain.Entities;

namespace VipersEcommerce.Application.Common.Mappings;

public class MappingProfile : Profile
{
    public MappingProfile()
    {
        // Customer mappings
        CreateMap<Customer, CustomerDto>();

        // Product mappings
        CreateMap<Product, ProductDto>();

        // Order mappings
        CreateMap<Order, OrderDto>();
        CreateMap<OrderProduct, OrderProductDto>()
            .ForMember(dest => dest.Product, opt => opt.Ignore()); // Will be mapped separately
    }
}
