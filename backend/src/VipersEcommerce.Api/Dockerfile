FROM mcr.microsoft.com/dotnet/sdk:9.0 AS build
WORKDIR /src

# Copy project files
COPY ["src/VipersEcommerce.Api/VipersEcommerce.Api.csproj", "VipersEcommerce.Api/"]
COPY ["src/VipersEcommerce.Application/VipersEcommerce.Application.csproj", "VipersEcommerce.Application/"]
COPY ["src/VipersEcommerce.Domain/VipersEcommerce.Domain.csproj", "VipersEcommerce.Domain/"]
COPY ["src/VipersEcommerce.Infrastructure/VipersEcommerce.Infrastructure.csproj", "VipersEcommerce.Infrastructure/"]

# Restore dependencies
RUN dotnet restore "VipersEcommerce.Api/VipersEcommerce.Api.csproj"

# Copy source code
COPY src/ .

# Build
WORKDIR "/src/VipersEcommerce.Api"
RUN dotnet build "VipersEcommerce.Api.csproj" -c Release -o /app/build

# Publish
RUN dotnet publish "VipersEcommerce.Api.csproj" -c Release -o /app/publish

# Final stage
FROM mcr.microsoft.com/dotnet/aspnet:9.0
WORKDIR /app
COPY --from=build /app/publish .
ENTRYPOINT ["dotnet", "VipersEcommerce.Api.dll"]
