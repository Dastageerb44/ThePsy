#!/usr/bin/env bash

echo "Setting up Java 17 for build..."

# Download OpenJDK 17
echo "Downloading OpenJDK 17..."
wget https://download.java.net/java/GA/jdk17.0.2/dfd4a8d0985749f896bed50d7138ee7f/8/GPL/openjdk-17.0.2_linux-x64_bin.tar.gz -O jdk17.tar.gz

# Extract the JDK
echo "Extracting JDK..."
tar -xzf jdk17.tar.gz

# Set up environment variables
export JAVA_HOME="$PWD/jdk-17.0.2"
export PATH="$JAVA_HOME/bin:$PATH"

echo "Java setup complete!"
echo "JAVA_HOME: $JAVA_HOME"
echo "Java version:"
java -version
