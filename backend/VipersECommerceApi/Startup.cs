using VipersECommerceApi.Config;
using VipersECommerceApi.Models;
using VipersECommerceApi.Models.DTOs;

namespace VipersECommerceApi;

public class Startup
{
    public IConfiguration Configuration { get; }

    public Startup(IConfiguration configuration)
    {
        Configuration = configuration;
    }

    public void ConfigureServices(IServiceCollection services)
    {
        services.AddCors(options =>
        {
            options.AddPolicy("AllowLocalhost3000", policy =>
            {
                policy.WithOrigins("http://localhost:3000")
                        .AllowAnyMethod()
                        .AllowAnyHeader()
                        .AllowCredentials(); // Required for cookies/session
            });
        });

        services.AddControllers();
        services.AddDbConfig(Configuration);
        services.AddDependencyInjectionConfig();

        services.AddAutoMapper(cfg =>
        {
            cfg.CreateMap<Customer, CustomerDto>();
            cfg.CreateMap<CustomerDto, Customer>();
            cfg.CreateMap<Order, OrderDto>();
            cfg.CreateMap<OrderDto, Order>();
            cfg.CreateMap<Product, ProductDto>();
            cfg.CreateMap<ProductDto, Product>();
            cfg.CreateMap<OrderProduct, OrderProductDto>();
            cfg.CreateMap<OrderProductDto, OrderProduct>();
        });
    }

    public void Configure(IApplicationBuilder app, IWebHostEnvironment env)
    {
        if (env.IsDevelopment())
        {
            app.UseDeveloperExceptionPage();
        }

        app.UseCors("AllowLocalhost3000");

        app.UseRouting();

        app.UseEndpoints(endpoints =>
        {
            endpoints.MapControllers();
            endpoints.MapGet("/api", () => "API is running 🚀");
        });
    }
}