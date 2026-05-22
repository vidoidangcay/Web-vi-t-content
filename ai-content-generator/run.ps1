#!/usr/bin/env pwsh
# AI Content Generator - Simple Run Script (PowerShell)

$JAVA_HOME = "C:\Program Files\Java\jdk-25"
$env:JAVA_HOME = $JAVA_HOME
$env:PATH = "$JAVA_HOME\bin;" + $env:PATH

Write-Host ""
Write-Host "======================================" -ForegroundColor Cyan
Write-Host "   AI Content Generator" -ForegroundColor Green
Write-Host "   Java: 25.0.1" -ForegroundColor Yellow
Write-Host "   Spring Boot: 3.4.1" -ForegroundColor Yellow
Write-Host "======================================" -ForegroundColor Cyan
Write-Host ""
Write-Host "Starting application..." -ForegroundColor Green
Write-Host "Access: http://localhost:8080" -ForegroundColor Magenta
Write-Host ""

cd (Split-Path -Parent $PSCommandPath)
& "C:\Users\^^\.maven\maven-3.9.16\bin\mvn.cmd" clean compile exec:java "-Dexec.mainClass=com.marketing.ai.AiContentGeneratorApplication" "-Dspring.classformat.ignore=true"
