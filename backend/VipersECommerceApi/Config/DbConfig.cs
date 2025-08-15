using Microsoft.EntityFrameworkCore;
using VipersECommerceApi.Data;

namespace VipersECommerceApi.Config;

public static class DbConfig
{
    public static IServiceCollection AddDbConfig(this IServiceCollection services, IConfiguration configuration)
    {
        var connectionString = Environment.GetEnvironmentVariable("ConnectionStrings__DefaultConnection")
                                  ?? configuration.GetConnectionString("DefaultConnection");

        services.AddDbContext<ApplicationDbContext>(options =>
            options.UseNpgsql(connectionString));
        return services;
    }
}