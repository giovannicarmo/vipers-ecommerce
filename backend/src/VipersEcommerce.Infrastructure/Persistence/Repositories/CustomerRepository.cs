using Microsoft.EntityFrameworkCore;
using VipersEcommerce.Domain.Entities;
using VipersEcommerce.Domain.Repositories;
using VipersEcommerce.Infrastructure.Persistence.Mappers;

namespace VipersEcommerce.Infrastructure.Persistence.Repositories;

public class CustomerRepository : ICustomerRepository
{
    private readonly ApplicationDbContext _context;

    public CustomerRepository(ApplicationDbContext context)
    {
        _context = context;
    }

    public async Task<Customer?> GetByIdAsync(int id)
    {
        var entity = await _context.Customers.FindAsync(id);
        return entity != null ? CustomerMapper.ToDomain(entity) : null;
    }

    public async Task<Customer?> GetByEmailAsync(string email)
    {
        var entity = await _context.Customers
            .FirstOrDefaultAsync(c => c.Email == email);
        
        return entity != null ? CustomerMapper.ToDomain(entity) : null;
    }

    public async Task<Customer> CreateAsync(Customer customer)
    {
        var entity = CustomerMapper.ToEntity(customer);
        _context.Customers.Add(entity);
        await _context.SaveChangesAsync();
        
        return CustomerMapper.ToDomain(entity);
    }
}
