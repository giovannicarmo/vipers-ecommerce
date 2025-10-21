# Create EF Core migration

param(
    [string]$MigrationName = "InitialCreate"
)

Write-Host "📝 Creating migration: $MigrationName" -ForegroundColor Cyan

Set-Location src/VipersEcommerce.Infrastructure

dotnet ef migrations add $MigrationName `
    --startup-project ../VipersEcommerce.Api `
    --context ApplicationDbContext `
    --output-dir Persistence/Migrations

if ($LASTEXITCODE -eq 0) {
    Write-Host "✅ Migration created successfully!" -ForegroundColor Green
} else {
    Write-Host "❌ Failed to create migration" -ForegroundColor Red
}

Set-Location ../..
