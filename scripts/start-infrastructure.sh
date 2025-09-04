#!/bin/bash

echo "Starting infrastructure services..."

cd infrastructure

# Start PostgreSQL, Redis, Kafka, InfluxDB
docker-compose up -d postgres redis zookeeper kafka influxdb

# Wait for services to be ready
echo "Waiting for services to start..."
sleep 30

# Start monitoring
docker-compose up -d prometheus grafana zipkin

echo "Infrastructure started successfully!"
echo "Services available at:"
echo "- PostgreSQL: localhost:5432"
echo "- Redis: localhost:6379"
echo "- Kafka: localhost:9092"
echo "- InfluxDB: localhost:8086"
echo "- Prometheus: http://localhost:9090"
echo "- Grafana: http://localhost:3000 (admin/admin)"
echo "- Zipkin: http://localhost:9411"