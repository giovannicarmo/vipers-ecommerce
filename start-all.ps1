# PowerShell script to start the entire Vipers E-Commerce stack

Write-Host "🚀 Starting Vipers E-Commerce Full Stack..." -ForegroundColor Cyan
Write-Host ""

# Check if Docker is running
Write-Host "Checking Docker..." -ForegroundColor Yellow
try {
    docker info | Out-Null
    Write-Host "✓ Docker is running" -ForegroundColor Green
}
catch {
    Write-Host "✗ Docker is not running. Please start Docker Desktop first." -ForegroundColor Red
    exit 1
}

Write-Host "" 
Write-Host "Building and starting services..." -ForegroundColor Yellow
Write-Host ""

# Start docker-compose with cleanup on exit
try {
    docker-compose up --build
}
catch {
    Write-Host "An error occurred while running docker-compose." -ForegroundColor Red
    Write-Host $_.Exception.Message -ForegroundColor Red
    exit 1
}
finally {
    Write-Host ""
    Write-Host "Shutting down services..." -ForegroundColor Yellow
    docker-compose down
    Write-Host "✓ Services stopped" -ForegroundColor Green
}