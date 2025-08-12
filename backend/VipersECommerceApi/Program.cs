using Microsoft.EntityFrameworkCore;
using VipersECommerceApi.Data;

var builder = WebApplication.CreateBuilder(args);

// DB connection
var connectionString = builder.Configuration.GetConnectionString("DefaultConnection");
builder.Services.AddDbContext<ApplicationDbContext>(options =>
    options.UseNpgsql(connectionString));

builder.Services.AddControllers();
builder.Services.AddEndpointsApiExplorer();

var app = builder.Build();

app.MapGet("/", () => Results.Ok("API is running 🚀"));
app.UseAuthorization();
app.MapControllers();

await app.RunAsync();
