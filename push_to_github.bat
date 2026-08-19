@echo off
setlocal
echo =========================================
echo  Uploading SeeInvisible Mod to GitHub
echo =========================================
echo.

set "GIT_CMD=%~dp0git-bin\cmd\git.exe"
if not exist "%GIT_CMD%" set "GIT_CMD=git"

set /p REPO_URL="Enter your GitHub Repository URL (e.g. https://github.com/username/see-invisible-mod.git): "

if "%REPO_URL%"=="" (
    echo Error: No repository URL provided. Exiting...
    pause
    exit /b
)

"%GIT_CMD%" init
"%GIT_CMD%" config user.name "xboyraa007"
"%GIT_CMD%" config user.email "xboyraa007@users.noreply.github.com"

"%GIT_CMD%" add .
"%GIT_CMD%" commit -m "Initial commit for SeeInvisible mod (Fabric 1.21.11)" 2>nul
"%GIT_CMD%" branch -M main
"%GIT_CMD%" remote add origin %REPO_URL% 2>nul || "%GIT_CMD%" remote set-url origin %REPO_URL%
"%GIT_CMD%" push -u origin main --force

echo.
echo =========================================
echo  Upload complete!
echo =========================================
pause
