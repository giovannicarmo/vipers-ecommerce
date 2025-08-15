using Microsoft.EntityFrameworkCore;
using VipersECommerceApi.Config;
using VipersECommerceApi.Data;
using VipersECommerceApi.Models;
using VipersECommerceApi.Models.DTOs;

var builder = WebApplication.CreateBuilder(args);

// Services
builder.Services.AddCors(options =>
{
    options.AddPolicy("AllowLocalhost3000", policy =>
    {
        policy.WithOrigins("http://localhost:3000")
              .AllowAnyMethod()
              .AllowAnyHeader()
              .AllowCredentials();
    });
});

var isRunningInContainer = Environment.GetEnvironmentVariable("DOTNET_RUNNING_IN_CONTAINER") == "true";

if (isRunningInContainer)
{
 builder.Configuration.AddJsonFile("appsettings.docker.json", optional: true);
}


builder.Services.AddControllers();

builder.Services.AddDbConfig(builder.Configuration);
builder.Services.AddDependencyInjectionConfig();

builder.Services.AddAutoMapper(cfg =>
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

var app = builder.Build();

if (app.Environment.IsDevelopment())
{
    app.UseDeveloperExceptionPage();
    ApplyMigrations(app);
}

app.UseCors("AllowLocalhost3000");

app.UseRouting();
app.MapGet("/api", () => "API is running 🚀");
app.MapControllers();

app.Run();

static void ApplyMigrations(WebApplication app)
{
    using var scope = app.Services.CreateScope();
    var dbContext = scope.ServiceProvider.GetRequiredService<ApplicationDbContext>();

    var pendingMigrations = dbContext.Database.GetPendingMigrations();
    if (pendingMigrations.Any())
    {
        Console.WriteLine("Applying pending migrations...");
        dbContext.Database.Migrate();
        Console.WriteLine("Migrations applied successfully.");
    }
    else
    {
        Console.WriteLine("No pending migrations found.");
    }
}
