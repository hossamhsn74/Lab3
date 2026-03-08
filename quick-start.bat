@echo off
REM Quick Start Script for MapReduce Lab 3 Docker Setup

echo.
echo =======================================
echo MapReduce Lab 3 - Docker Quick Start
echo =======================================
echo.

REM Check if Docker is installed
docker --version >nul 2>&1
if %errorlevel% neq 0 (
    echo ERROR: Docker is not installed or not in PATH
    echo Please install Docker Desktop from https://www.docker.com/products/docker-desktop
    pause
    exit /b 1
)

echo [1] Building Ubuntu container image and starting...
echo INFO: Using Ubuntu 20.04 base image with Java 11 and Hadoop 3.3.4
echo.
echo Mapping ports to avoid conflicts:
echo   YARN:           18088 (container 8088)
echo   HDFS NameNode:  19000 (container 9000)
echo   HDFS Web UI:    15070 (container 50070)
echo   SSH:            2222  (container 22)
echo.

docker compose down >nul 2>&1
docker compose up -d

if %errorlevel% neq 0 (
    echo.
    echo ERROR: Failed to start Docker container
    echo.
    echo TROUBLESHOOTING:
    echo 1. Make sure Docker Desktop is running
    echo 2. Try running PowerShell as Administrator
    echo 3. Check if ports are in use: netstat -ano ^| findstr :18088
    echo 4. Close any conflicting applications
    echo 5. Try: docker compose down && docker compose up -d
    echo.
    pause
    exit /b 1
)

echo [2] Waiting for container to be ready...
timeout /t 5 /nobreak

echo [3] Entering container bash shell...
docker compose exec hadoop /bin/bash

echo.
echo =======================================
echo You are now in the container
echo =======================================
echo.
echo IMPORTANT: The web interfaces are now at:
echo   HDFS NameNode: http://localhost:15070
echo   YARN Manager:  http://localhost:18088
echo   Job History:   http://localhost:19888
echo.
echo Run the following commands:
echo.
echo   cd /workspace
echo   chmod +x init-hadoop.sh
echo   ./init-hadoop.sh
echo.
echo Then run:
echo.
echo   chmod +x terun.sh
echo   ./terun.sh
echo.
echo =======================================
echo.
