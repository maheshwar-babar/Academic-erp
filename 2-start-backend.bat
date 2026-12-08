@echo off
cd /d "%~dp0"
call settings.bat
set "JAVA_HOME="
for /d %%D in ("C:\Program Files\Eclipse Adoptium\jdk-21*") do set "JAVA_HOME=%%~fD"
if not defined JAVA_HOME goto nojava
set "PATH=%JAVA_HOME%\bin;%PATH%"
where mvn >nul 2>nul || goto nomvn
cd backend
call mvn spring-boot:run
goto end
:nojava
echo ERROR: Java 21 not found. Run: winget install EclipseAdoptium.Temurin.21.JDK
goto end
:nomvn
echo ERROR: mvn not found. Add the Maven bin folder to Path.
:end
pause
