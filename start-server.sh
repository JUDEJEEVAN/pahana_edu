#!/bin/bash
# Start development server script for pahana_edu

echo "Starting Pahana Edu Development Server..."

# Build and deploy WAR
echo "Building and deploying WAR file..."
mvn clean package

# Start Tomcat
echo "Starting Tomcat server..."
./tomcat/bin/startup.sh

echo ""
echo "Server started! Access your application at:"
echo "http://localhost:8080/pahana_edu"
echo ""
echo "To stop the server, run: ./stop-server.sh"