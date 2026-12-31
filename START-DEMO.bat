@echo off
setlocal
set "ROOT=%~dp0"

echo ============================================================
echo   GLOBAL PUZZLE CHALLENGE - STARTING LIVE DEMO
echo ============================================================

rem 1) Start the full app (React UI + REST API) from the Spring Boot jar on port 8080
call "%ROOT%RUN.bat"
if errorlevel 1 (
  pause
  exit /b 1
)

rem 2) Optional: also start the Vite dev server on port 5173
netstat -ano | findstr /r /c:":5173 .*LISTENING" >nul
if errorlevel 1 (
  if not exist "%ROOT%frontend\node_modules" (
    pushd "%ROOT%frontend"
    call npm install
    popd
  )
  start "GPC Frontend Dev (Vite)" /D "%ROOT%frontend" cmd /k npx vite --host 127.0.0.1 --port 5173
)

echo.
echo Demo is live:
echo   App (single server) : http://localhost:8080
echo   Dev UI (Vite)       : http://localhost:5173
echo   H2 Console          : http://localhost:8080/h2-console  (JDBC: jdbc:h2:mem:puzzledb, user sa, blank password)
echo   Admin login         : admin / Admin@123
echo.
endlocal
