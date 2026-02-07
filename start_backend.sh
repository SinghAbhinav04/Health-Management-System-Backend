#!/bin/bash
# Start all microservices in the background

echo "Starting API Gateway..."
java -jar api-gateway/target/api-gateway-0.0.1-SNAPSHOT.jar > api-gateway.log 2>&1 &

echo "Starting Auth Service..."
java -jar auth-service/target/auth-service-0.0.1-SNAPSHOT.jar > auth-service.log 2>&1 &

echo "Starting Patient Service..."
java -jar patient-service/target/patient-service-0.0.1-SNAPSHOT.jar > patient-service.log 2>&1 &

echo "Starting Doctor Service..."
java -jar doctor-service/target/doctor-service-0.0.1-SNAPSHOT.jar > doctor-service.log 2>&1 &

echo "Starting Appointment Service..."
java -jar appointment-service/target/appointment-service-0.0.1-SNAPSHOT.jar > appointment-service.log 2>&1 &

echo "Starting Records Service..."
java -jar records-service/target/records-service-0.0.1-SNAPSHOT.jar > records-service.log 2>&1 &

echo "Starting Notification Service..."
java -jar notification-service/target/notification-service-0.0.1-SNAPSHOT.jar > notification-service.log 2>&1 &

echo "All services started! Check *.log files for output."
echo "Frontend is running at http://localhost:5173"
