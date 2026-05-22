#!/bin/bash
# AI Content Generator - Simple Run Script (Bash)

export JAVA_HOME="/usr/lib/jvm/java-25-openjdk"
export PATH="$JAVA_HOME/bin:$PATH"

echo ""
echo "======================================"
echo "   AI Content Generator"
echo "   Java: 25.0.1"
echo "   Spring Boot: 3.4.1"
echo "======================================"
echo ""
echo "Starting application..."
echo "Access: http://localhost:8080"
echo ""

cd "$(dirname "$0")"
mvn clean compile exec:java -Dexec.mainClass="com.marketing.ai.AiContentGeneratorApplication" -Dspring.classformat.ignore=true
