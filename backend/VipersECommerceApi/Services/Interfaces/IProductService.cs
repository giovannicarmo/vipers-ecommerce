using VipersECommerceApi.Models;
using VipersECommerceApi.Models.DTOs;

namespace VipersECommerceApi.Services;

public interface IProductService
{
    Task<List<Product>> GetAllAndCreateNewOnes(List<ProductDto> productDtos);
    // Task<IEnumerable<ProductDto>> CreateManyAsync(IEnumerable<ProductDto> productDtos);
    // Task<IEnumerable<ProductDto>> GetAllByIdsAsync(IEnumerable<int> ids);
}