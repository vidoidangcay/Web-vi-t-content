$mavenUrl = "https://archive.apache.org/dist/maven/maven-3/3.9.4/binaries/apache-maven-3.9.4-bin.zip"
$mavenZip = "C:\temp\maven.zip"
$mavenDir = "C:\maven"

# Create temp directory
if (!(Test-Path "C:\temp")) {
    New-Item -ItemType Directory -Path "C:\temp" -Force | Out-Null
}

# Download Maven
Write-Host "📥 Downloading Maven 3.9.4..."
$ProgressPreference = 'SilentlyContinue'
Invoke-WebRequest -Uri $mavenUrl -OutFile $mavenZip

# Extract Maven
Write-Host "📦 Extracting Maven..."
Expand-Archive -Path $mavenZip -DestinationPath "C:\" -Force

# Rename directory
Rename-Item -Path "C:\apache-maven-3.9.4" -NewName "maven" -Force -ErrorAction SilentlyContinue

# Add Maven to PATH
$env:PATH = "C:\maven\bin;$env:PATH"
$regPath = "HKLM:\SYSTEM\CurrentControlSet\Control\Session Manager\Environment"
$pathValue = (Get-ItemProperty -Path $regPath -Name PATH).PATH

if (!($pathValue -contains "C:\maven\bin")) {
    Set-ItemProperty -Path $regPath -Name PATH -Value "$pathValue;C:\maven\bin"
}

# Verify Maven
Write-Host "✅ Verifying Maven installation..."
mvn --version

Write-Host "✅ Maven installed successfully!"
Write-Host "Run: mvn clean install -DskipTests"
