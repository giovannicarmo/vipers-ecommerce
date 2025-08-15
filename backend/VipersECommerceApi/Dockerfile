# Use the official Microsoft .NET SDK image for building
FROM mcr.microsoft.com/dotnet/sdk:9.0 AS build
WORKDIR /app

# Grant that application will be running in container environment
ENV DOTNET_RUNNING_IN_CONTAINER=true

# Copy all application files and restore dependencies
COPY . .
RUN dotnet restore

# Copy the rest of the application files

# Build the project
RUN dotnet build -c Release --no-restore

# Publish the application
RUN dotnet publish -c Release -o /app/publish --no-build

# Use the official Microsoft ASP.NET Core runtime image for running
FROM mcr.microsoft.com/dotnet/aspnet:9.0 AS final
WORKDIR /app
COPY --from=build /app/publish .

# Set the entrypoint for the container
ENTRYPOINT ["dotnet", "VipersECommerceApi.dll"]