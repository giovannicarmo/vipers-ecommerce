using VipersECommerceApi.Repositories;
using VipersECommerceApi.Repositories.Interfaces;
using VipersECommerceApi.Services;

namespace VipersECommerceApi.Config;

public static class DependencyInjectionConfig
{
    public static IServiceCollection AddDependencyInjectionConfig(this IServiceCollection services)
    {
        // Register services here
        services.AddScoped<ICustomerService, CustomerService>();
        services.AddScoped<IOrderService, OrderService>();

        // Register repositories here
        services.AddScoped<ICustomerRepository, CustomerRepository>();
        services.AddScoped<IOrderRepository, OrderRepository>();

        return services;
    }
}