@echo off
title Global Puzzle Challenge - Live Demo Launcher
set ROOT=%~dp0

echo ============================================================
echo   GLOBAL PUZZLE CHALLENGE - STARTING LIVE DEMO
echo ============================================================

if not exist "%ROOT%backend\target\global-puzzle-backend-1.0.0.jar" (
  echo Backend jar not found. Building with Maven...
  pushd "%ROOT%backend"
  call mvn -q -DskipTests package
  popd
)

echo [1/2] Starting Spring Boot backend on http://localhost:8080 ...
start "GPC Backend (Spring Boot)" cmd /k "cd /d "%ROOT%backend" && java -jar target\global-puzzle-backend-1.0.0.jar --spring.profiles.active=dev"

echo [2/2] Starting React frontend on http://localhost:5173 ...
if not exist "%ROOT%frontend\node_modules" (
  pushd "%ROOT%frontend"
  call npm install
  popd
)
start "GPC Frontend (Vite)" cmd /k "cd /d "%ROOT%frontend" && npx vite --host 127.0.0.1 --port 5173"

echo Waiting for servers to come up...
timeout /t 15 /nobreak >nul
start "" http://localhost:5173

echo.
echo Demo is live:
echo   Frontend : http://localhost:5173
echo   Backend  : http://localhost:8080
echo   H2 Console: http://localhost:8080/h2-console  (JDBC: jdbc:h2:mem:puzzledb, user sa, blank password)
echo   Admin login: admin / Admin@123
echo.
pause
