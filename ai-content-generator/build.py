#!/usr/bin/env python3
"""
Simple Python build script for AI Content Generator
Downloads Maven and builds the project
"""

import os
import sys
import subprocess
import zipfile
import urllib.request
from pathlib import Path

def download_maven():
    """Download Maven binary"""
    maven_url = "https://archive.apache.org/dist/maven/maven-3/3.9.5/binaries/apache-maven-3.9.5-bin.zip"
    maven_zip = ".mvn/maven.zip"
    maven_dir = ".mvn/apache-maven-3.9.5"
    
    os.makedirs(".mvn", exist_ok=True)
    
    print("📥 Downloading Maven...")
    try:
        urllib.request.urlretrieve(maven_url, maven_zip)
        print("✅ Maven downloaded")
        
        print("📦 Extracting Maven...")
        with zipfile.ZipFile(maven_zip, 'r') as zip_ref:
            zip_ref.extractall(".mvn")
        os.remove(maven_zip)
        print("✅ Maven extracted")
        
        return maven_dir
    except Exception as e:
        print(f"❌ Error: {e}")
        return None

def run_build(maven_dir):
    """Run Maven build"""
    mvn_cmd = os.path.join(os.getcwd(), maven_dir, "bin", "mvn.cmd" if os.name == "nt" else "mvn")
    
    print(f"\n🔨 Building project...")
    print(f"Using Maven: {mvn_cmd}")
    try:
        result = subprocess.run([
            mvn_cmd, 
            "clean", "install", 
            "-DskipTests"
        ], check=True, cwd=os.getcwd())
        print("✅ Build successful!")
        return True
    except subprocess.CalledProcessError as e:
        print(f"❌ Build failed: {e}")
        return False

if __name__ == "__main__":
    os.chdir(Path(__file__).parent)
    
    maven_dir = download_maven()
    if maven_dir:
        success = run_build(maven_dir)
        sys.exit(0 if success else 1)
    else:
        sys.exit(1)
