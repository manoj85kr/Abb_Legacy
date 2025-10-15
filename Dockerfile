# Multi-stage Dockerfile for Unified Console AI Admin Automation Framework
# Optimized for AMD64 architecture with robust, maintainable, and reusable container setup

# Stage 1: Base Image with Java 21 and Maven
FROM openjdk:21-jdk-slim AS base

# Set environment variables
ENV JAVA_HOME=/usr/local/openjdk-21
ENV MAVEN_HOME=/opt/maven
ENV PATH=$MAVEN_HOME/bin:$PATH
ENV DEBIAN_FRONTEND=noninteractive

# Install system dependencies
RUN apt-get update && apt-get install -y \
    wget \
    curl \
    unzip \
    gnupg \
    software-properties-common \
    ca-certificates \
    && rm -rf /var/lib/apt/lists/*

# Install Maven
ARG MAVEN_VERSION=3.9.6
RUN wget https://archive.apache.org/dist/maven/maven-3/${MAVEN_VERSION}/binaries/apache-maven-${MAVEN_VERSION}-bin.tar.gz \
    && tar -xzf apache-maven-${MAVEN_VERSION}-bin.tar.gz -C /opt \
    && ln -s /opt/apache-maven-${MAVEN_VERSION} /opt/maven \
    && rm apache-maven-${MAVEN_VERSION}-bin.tar.gz

# Stage 2: Build Stage
FROM base AS build

# Set working directory
WORKDIR /app

# Copy Maven files first for better layer caching
COPY pom.xml .
COPY testng.xml .

# Download dependencies (this layer will be cached if pom.xml doesn't change)
RUN mvn dependency:go-offline -B

# Copy source code
COPY src ./src

# Build the application
RUN mvn clean compile test-compile -DskipTests

# Stage 3: Runtime Stage with Browser Support
FROM base AS runtime

# Install Chrome and ChromeDriver for AMD64
RUN wget -q -O - https://dl.google.com/linux/linux_signing_key.pub | apt-key add - \
    && echo "deb [arch=amd64] http://dl.google.com/linux/chrome/deb/ stable main" >> /etc/apt/sources.list.d/google-chrome.list \
    && apt-get update \
    && apt-get install -y google-chrome-stable \
    && rm -rf /var/lib/apt/lists/*

# Install Firefox for AMD64
RUN apt-get update \
    && apt-get install -y firefox-esr \
    && rm -rf /var/lib/apt/lists/*

# Install additional dependencies for browser automation
RUN apt-get update && apt-get install -y \
    xvfb \
    x11vnc \
    fluxbox \
    wmctrl \
    xfonts-100dpi \
    xfonts-75dpi \
    xfonts-scalable \
    xfonts-cyrillic \
    x11-apps \
    && rm -rf /var/lib/apt/lists/*

# Create non-root user for security
RUN groupadd -r automation && useradd -r -g automation -s /bin/bash automation

# Set working directory
WORKDIR /app

# Copy built application from build stage
COPY --from=build /app/target ./target
COPY --from=build /app/src ./src
COPY --from=build /app/pom.xml .
COPY --from=build /app/testng.xml .

# Copy Maven wrapper and settings
COPY --from=build /opt/maven ./maven

# Create directories for test outputs and reports
RUN mkdir -p /app/test-output/screenshots \
    && mkdir -p /app/Test_Results \
    && mkdir -p /app/screenshots

# Set ownership to automation user
RUN chown -R automation:automation /app

# Switch to non-root user
USER automation

# Set environment variables for browser automation
ENV DISPLAY=:99
ENV CHROME_BIN=/usr/bin/google-chrome
ENV FIREFOX_BIN=/usr/bin/firefox-esr

# Expose port for VNC (optional, for debugging)
EXPOSE 5900

# Health check to ensure the container is ready
HEALTHCHECK --interval=30s --timeout=10s --start-period=5s --retries=3 \
    CMD java -version && google-chrome --version || exit 1

# Default command - can be overridden
CMD ["mvn", "clean", "test"]

# Labels for metadata
LABEL maintainer="Automation Team"
LABEL version="1.0-SNAPSHOT"
LABEL description="Unified Console AI Admin Automation Framework"
LABEL framework="Selenium 4.18.1 + TestNG 7.7.1 + Java 21"
LABEL architecture="amd64"
