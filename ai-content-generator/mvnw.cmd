@REM Licensed to the Apache Software Foundation (ASF) under one
@REM or more contributor license agreements.  See the NOTICE file
@REM distributed with this work for additional information
@REM regarding copyright ownership.  The ASF licenses this file
@REM to you under the Apache License, Version 2.0 (the
@REM "License"); you may not use this file except in compliance
@REM with the License.  You may obtain a copy of the License at
@REM
@REM    http://www.apache.org/licenses/LICENSE-2.0
@REM
@REM Unless required by applicable law or agreed to in writing,
@REM software distributed under the License is distributed on an
@REM "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY
@REM KIND, either express or implied.  See the License for the
@REM specific language governing permissions and limitations
@REM under the License.

@echo off
setlocal enabledelayedexpansion

set "DIRNAME=%~dp0"
set "MAVEN_HOME=%DIRNAME%.mvn"
set "MAVEN_OPTS=%MAVEN_OPTS%"
set "MAVEN_CMD_LINE_ARGS=%*"

if not exist "%MAVEN_HOME%\bin\mvn.cmd" (
    echo Downloading Maven 3.9.4...
    powershell -NoProfile -ExecutionPolicy Bypass -Command "& {
        $url = 'https://archive.apache.org/dist/maven/maven-3/3.9.4/binaries/apache-maven-3.9.4-bin.zip'
        $output = '%MAVEN_HOME%\..\maven.zip'
        $wc = New-Object System.Net.WebClient
        $wc.DownloadFile($url, $output)
        Add-Type -AssemblyName System.IO.Compression.FileSystem
        [System.IO.Compression.ZipFile]::ExtractToDirectory($output, '%DIRNAME%..')
        Rename-Item -Path '%DIRNAME%..\apache-maven-3.9.4' -NewName '.mvn' -Force
        Remove-Item $output
    }"
)

"%MAVEN_HOME%\bin\mvn.cmd" %MAVEN_CMD_LINE_ARGS%
