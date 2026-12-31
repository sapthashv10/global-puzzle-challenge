@echo off
setlocal
set "ROOT=%~dp0"
set "JAR=%ROOT%backend\target\global-puzzle-backend-1.0.0.jar"

netstat -ano | findstr /r /c:":8080 .*LISTENING" >nul
if not errorlevel 1 (
  echo Global Puzzle Challenge is already running at http://localhost:8080
  if not "%NO_BROWSER%"=="1" start "" "http://localhost:8080"
  exit /b 0
)

if not exist "%JAR%" (
  echo Backend jar not found. Building with Maven...
  pushd "%ROOT%backend"
  call mvn -q -DskipTests package
  if errorlevel 1 (
    echo Build failed. Install Maven or put a prebuilt jar in backend\target.
    popd
    pause
    exit /b 1
  )
  popd
)

echo Starting Global Puzzle Challenge at http://localhost:8080 ...
start "Global Puzzle Challenge Server" /D "%ROOT%backend" cmd /k java -jar target\global-puzzle-backend-1.0.0.jar --spring.profiles.active=dev

echo Waiting for server to start...
powershell -NoProfile -Command "$u='http://localhost:8080/api/puzzles'; for($i=0;$i -lt 40;$i++){ try { if((Invoke-WebRequest -Uri $u -UseBasicParsing -TimeoutSec 2).StatusCode -eq 200){ exit 0 } } catch {}; Start-Sleep -Milliseconds 750 }; exit 1"
if errorlevel 1 (
  echo Server did not start in time. Check the server window for errors.
  pause
  exit /b 1
)

echo Ready: http://localhost:8080
echo Admin login: admin / Admin@123
if not "%NO_BROWSER%"=="1" start "" "http://localhost:8080"
endlocal
