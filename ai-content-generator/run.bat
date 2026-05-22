@echo off
REM AI Content Generator - Simple Run Script
REM Set Java 25 path and run Spring Boot

set JAVA_HOME=C:\Program Files\Java\jdk-25
set PATH=%JAVA_HOME%\bin;%PATH%

echo.
echo ======================================
echo   AI Content Generator
echo   Java: 25.0.1
echo   Spring Boot: 3.4.1
echo ======================================
echo.
echo Starting application...
echo Access: http://localhost:8080
echo.

cd /d "%~dp0"
call "C:\Users\^^\.maven\maven-3.9.16\bin\mvn.cmd" clean compile exec:java "-Dexec.mainClass=com.marketing.ai.AiContentGeneratorApplication" "-Dspring.classformat.ignore=true"

pause
