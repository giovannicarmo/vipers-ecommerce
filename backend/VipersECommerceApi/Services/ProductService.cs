using AutoMapper;
using VipersECommerceApi.Models;
using VipersECommerceApi.Models.DTOs;
using VipersECommerceApi.Repositories;

namespace VipersECommerceApi.Services;

public class ProductService : IProductService
{
    private readonly ILogger<ProductService> _logger;
    private readonly IMapper _mapper;
    private readonly IProductRepository _productRepository;

    public ProductService(
        ILogger<ProductService> logger,
        IMapper mapper,
        IProductRepository productRepository)
    {
        _logger = logger;
        _mapper = mapper;
        _productRepository = productRepository;
    }

    public async Task<List<Product>> GetAllAndCreateNewOnes(List<ProductDto> productDtos)
    {
        _logger.LogInformation("Getting existing products.");
        var existingProducts = await _productRepository.GetAllByIdsAsync(productDtos.Select(p => p.Id));
        var existingProductIds = existingProducts.Select(p => p.Id).ToHashSet();

        _logger.LogInformation("Verifying products to create.");
        var newProducts = productDtos
            .Where(dto => !existingProductIds.Contains(dto.Id))
            .Select(_mapper.Map<Product>)
            .ToList();

        if (newProducts.Any())
        {
            _logger.LogInformation("Creating new products: {0}.", string.Join(", ", newProducts.Select(p => p.Title)));
            await _productRepository.CreateManyAsync(newProducts);
        }

        return existingProducts.Concat(newProducts).ToList();
    }
}