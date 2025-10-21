# Run Vipers E-Commerce API locally

Write-Host "🚀 Starting Vipers E-Commerce API..." -ForegroundColor Cyan

# Check if database is running
Write-Host "`n🔍 Checking PostgreSQL database..." -ForegroundColor Yellow
$dbRunning = docker ps --filter "name=vipers_postgres" --format "{{.Names}}"

if (-not $dbRunning) {
    Write-Host "⚠️  Database not running. Starting PostgreSQL..." -ForegroundColor Yellow
    docker-compose up -d
    Start-Sleep -Seconds 5
    Write-Host "✅ Database started" -ForegroundColor Green
} else {
    Write-Host "✅ Database is already running" -ForegroundColor Green
}

# Run the API
Write-Host "`n🌐 Starting API on http://localhost:5000..." -ForegroundColor Yellow
Set-Location src/VipersEcommerce.Api
dotnet run

Set-Location ../..
