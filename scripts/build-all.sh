#!/bin/bash

echo "Building all microservices..."

# Build parent project
mvn clean install -DskipTests

# Build each service
services=("api-gateway" "service-discovery" "user-service" "motel-service" "reservation-service" "payment-service" "notification-service" "analytics-service")

for service in "${services[@]}"
do
    echo "Building $service..."
    cd $service
    mvn clean package -DskipTests
    cd ..
done

echo "Build completed successfully!"