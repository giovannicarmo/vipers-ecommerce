#!/bin/bash

# Bash script to start the entire Vipers E-Commerce stack

echo "🚀 Starting Vipers E-Commerce Full Stack..."
echo ""

# Check if Docker is running
echo "Checking Docker..."
if ! docker info > /dev/null 2>&1; then
    echo "✗ Docker is not running. Please start Docker first."
    exit 1
fi
echo "✓ Docker is running"

echo ""
echo "Building and starting services..."
echo ""

# Start docker-compose
docker-compose up --build

# Cleanup on exit
trap 'echo ""; echo "Shutting down services..."; docker-compose down; echo "✓ Services stopped"; exit 0' INT
