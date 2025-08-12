using VipersBackend;
using VipersECommerceApi.Mappings;
using VipersECommerceApi.Repositories;
using VipersECommerceApi.Services;

namespace VipersECommerceApi.Config;

public static class DependencyInjectionConfig
{
    public static IServiceCollection AddDependencyInjectionConfig(this IServiceCollection services)
    {
        // Register services here
        services.AddScoped<ICustomerService, CustomerService>();

        // Register repositories here
        services.AddScoped<ICustomerRepository, CustomerRepository>();

        return services;
    }
}