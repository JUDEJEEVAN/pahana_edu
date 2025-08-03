# Pahana Edu Development Setup

This project now includes a local Tomcat server and automatic deployment setup.

## Quick Start

1. **Start the server**: `./start-server.sh`
2. **Access the application**: http://localhost:8080/pahana_edu
3. **Stop the server**: `./stop-server.sh`

## Development Workflow

The setup now includes:
- **Local Tomcat**: Copied to `./tomcat/` directory
- **Automatic WAR deployment**: Maven builds directly to `tomcat/webapps/`
- **Symlink deployment**: WAR file is symlinked for instant updates
- **Startup scripts**: Easy one-command server start/stop

## Manual Operations

- **Build only**: `mvn clean package`
- **Start Tomcat manually**: `./tomcat/bin/startup.sh`
- **Stop Tomcat manually**: `./tomcat/bin/shutdown.sh`

## Benefits

- No need to copy files manually
- WAR file automatically deploys on build
- Self-contained development environment
- Quick server start/stop with scripts