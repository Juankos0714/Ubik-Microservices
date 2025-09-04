#!/bin/bash

echo "Starting all microservices..."

# Start service discovery first
cd service-discovery
mvn spring-boot:run &
EUREKA_PID=$!

# Wait for Eureka to start
sleep 20

# Start all other services
cd ../api-gateway
mvn spring-boot:run &

cd ../user-service
mvn spring-boot:run &

cd ../motel-service
mvn spring-boot:run &

cd ../reservation-service
mvn spring-boot:run &

cd ../payment-service
mvn spring-boot:run &

cd ../notification-service
mvn spring-boot:run &

cd ../analytics-service
mvn spring-boot:run &

echo "All services started!"
echo "Services available at:"
echo "- Eureka Dashboard: http://localhost:8761"
echo "- API Gateway: http://localhost:8080"
echo "- User Service: http://localhost:8081"
echo "- Motel Service: http://localhost:8082"
echo "- Reservation Service: http://localhost:8083"
echo "- Payment Service: http://localhost:8084"
echo "- Notification Service: http://localhost:8085"
echo "- Analytics Service: http://localhost:8086"

# Keep script running
wait