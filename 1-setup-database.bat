@echo off
cd /d "%~dp0"
call settings.bat
where mysql >nul 2>nul || goto nomysql
powershell -NoProfile -Command "(Get-Content 'database\insert_fee_data.sql') -replace '^SET @admin_email .*', ('SET @admin_email = ''' + $env:ADMIN_EMAIL.ToLower() + ''';') -replace '^SET @student_email .*', ('SET @student_email = ''' + $env:STUDENT_EMAIL.ToLower() + ''';') | Set-Content -Encoding ASCII \"$env:TEMP\erp_insert.sql\""
if errorlevel 1 goto failed
copy /b database\create_fee_tables.sql+database\alter_fee_tables.sql+"%TEMP%\erp_insert.sql" "%TEMP%\erp_all.sql" >nul
echo WARNING: this erases and recreates the academic_erp database.
echo Enter your MySQL root password when asked.
mysql -u root -p < "%TEMP%\erp_all.sql"
if errorlevel 1 goto failed
echo SUCCESS: database is ready.
goto end
:nomysql
echo ERROR: mysql was not found. Add the MySQL bin folder to Path.
goto end
:failed
echo ERROR: database setup failed. Send the message shown above.
:end
pause
