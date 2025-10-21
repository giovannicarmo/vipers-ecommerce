# Build script for Vipers E-Commerce Clean Architecture

Write-Host "🏗️  Building Vipers E-Commerce Backend (Clean Architecture)..." -ForegroundColor Cyan

# Restore dependencies
Write-Host "`n📦 Restoring NuGet packages..." -ForegroundColor Yellow
dotnet restore VipersEcommerce.sln

if ($LASTEXITCODE -ne 0) {
    Write-Host "❌ Failed to restore packages" -ForegroundColor Red
    exit 1
}

# Build solution
Write-Host "`n🔨 Building solution..." -ForegroundColor Yellow
dotnet build VipersEcommerce.sln --configuration Release --no-restore

if ($LASTEXITCODE -ne 0) {
    Write-Host "❌ Build failed" -ForegroundColor Red
    exit 1
}

Write-Host "`n✅ Build completed successfully!" -ForegroundColor Green
Write-Host "`nNext steps:" -ForegroundColor Cyan
Write-Host "  1. Start database: docker-compose up -d" -ForegroundColor White
Write-Host "  2. Create migration: cd src/VipersEcommerce.Infrastructure && dotnet ef migrations add InitialCreate --startup-project ../VipersEcommerce.Api" -ForegroundColor White
Write-Host "  3. Run API: cd src/VipersEcommerce.Api && dotnet run" -ForegroundColor White
