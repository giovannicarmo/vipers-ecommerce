using AutoMapper;
using VipersECommerceApi.Models;
using VipersECommerceApi.Models.DTOs;

namespace VipersECommerceApi.Mappings;

public class AutoMapperProfile : Profile
{
    public AutoMapperProfile()
    {
        CreateMap<Customer, CustomerDto>().ReverseMap();
    }
}
