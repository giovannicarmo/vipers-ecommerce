using Microsoft.EntityFrameworkCore;
using Serilog;
using VipersEcommerce.Application;
using VipersEcommerce.Infrastructure;
using VipersEcommerce.Infrastructure.Persistence;

var builder = WebApplication.CreateBuilder(args);

// Configure Serilog
Log.Logger = new LoggerConfiguration()
    .ReadFrom.Configuration(builder.Configuration)
    .WriteTo.Console()
    .CreateLogger();

builder.Host.UseSerilog();

// Add services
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

builder.Services.AddControllers();

// Add Swagger/OpenAPI
builder.Services.AddEndpointsApiExplorer();
builder.Services.AddSwaggerGen(options =>
{
    options.SwaggerDoc("v1", new Microsoft.OpenApi.Models.OpenApiInfo
    {
        Title = "Vipers E-Commerce API",
        Version = "v1",
        Description = "Clean Architecture API for Vipers E-Commerce platform",
        Contact = new Microsoft.OpenApi.Models.OpenApiContact
        {
            Name = "Vipers Team"
        }
    });

    // Include XML comments if available
    var xmlFile = $"{System.Reflection.Assembly.GetExecutingAssembly().GetName().Name}.xml";
    var xmlPath = Path.Combine(AppContext.BaseDirectory, xmlFile);
    if (File.Exists(xmlPath))
    {
        options.IncludeXmlComments(xmlPath);
    }
});

// Add Clean Architecture layers
builder.Services.AddApplication();
builder.Services.AddInfrastructure(builder.Configuration);

var app = builder.Build();

// Configure middleware
if (app.Environment.IsDevelopment())
{
    app.UseSwagger();
    app.UseSwaggerUI(options =>
    {
        options.SwaggerEndpoint("/swagger/v1/swagger.json", "Vipers E-Commerce API v1");
    });
    app.UseDeveloperExceptionPage();
}

// Apply pending migrations
await ApplyMigrationsAsync(app);

app.UseSerilogRequestLogging();
app.UseCors("AllowLocalhost3000");
app.UseRouting();

app.MapGet("/api", () => "API is running 🚀")
    .WithName("HealthCheck")
    .WithTags("Health");

app.MapControllers();

try
{
    Log.Information("Starting Vipers E-Commerce API");
    await app.RunAsync();
}
catch (Exception ex)
{
    Log.Fatal(ex, "Application terminated unexpectedly");
}
finally
{
    Log.CloseAndFlush();
}

static async Task ApplyMigrationsAsync(WebApplication app)
{
    using var scope = app.Services.CreateScope();
    var dbContext = scope.ServiceProvider.GetRequiredService<ApplicationDbContext>();

    var pendingMigrations = await dbContext.Database.GetPendingMigrationsAsync();
    if (pendingMigrations.Any())
    {
        Log.Information("Applying pending migrations...");
        await dbContext.Database.MigrateAsync();
        Log.Information("Migrations applied successfully");
    }
    else
    {
        Log.Information("No pending migrations found");
    }
}
