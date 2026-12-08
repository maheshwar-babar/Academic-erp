@echo off
cd /d "%~dp0"
call settings.bat
cd frontend
> .env echo VITE_GOOGLE_CLIENT_ID=%GOOGLE_CLIENT_ID%
>> .env echo VITE_API_BASE_URL=http://localhost:8080
call npm install
if errorlevel 1 goto end
call npm run dev
:end
pause
