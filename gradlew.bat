@if "%DEBUG%"=="" @echo off
set DIRNAME=%~dp0
if "%DIRNAME%"=="" set DIRNAME=.
"%DIRNAME%gradle-bin\gradle-9.0.0\bin\gradle.bat" %*
