using Microsoft.EntityFrameworkCore;
using VipersEcommerce.Domain.Entities;
using VipersEcommerce.Domain.Repositories;
using VipersEcommerce.Infrastructure.Persistence.Mappers;

namespace VipersEcommerce.Infrastructure.Persistence.Repositories;

public class ProductRepository : IProductRepository
{
    private readonly ApplicationDbContext _context;

    public ProductRepository(ApplicationDbContext context)
    {
        _context = context;
    }

    public async Task<IEnumerable<Product>> CreateManyAsync(IEnumerable<Product> products)
    {
        var entities = products.Select(ProductMapper.ToEntity).ToList();
        _context.Products.AddRange(entities);
        await _context.SaveChangesAsync();
        
        return entities.Select(ProductMapper.ToDomain);
    }

    public async Task<IEnumerable<Product>> GetAllByIdsAsync(IEnumerable<int> ids)
    {
        var entities = await _context.Products
            .Where(p => ids.Contains(p.Id))
            .ToListAsync();
        
        return entities.Select(ProductMapper.ToDomain);
    }
}
