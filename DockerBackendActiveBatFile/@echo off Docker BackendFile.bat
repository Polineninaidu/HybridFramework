@echo off
cd /d "C:\Users\Harish Naidu\Downloads\Hybrid\infra"

echo Pulling Docker images...
docker-compose -f docker-compose-web.yaml pull

echo Starting Docker containers...
docker-compose -f docker-compose-web.yaml up -d

echo Showing running containers...
docker ps

pause
