#!/bin/bash
set -e

echo "--------------------------------------------"
echo " COMPILANDO MODULO: payment.order.domain"
echo "--------------------------------------------"
cd payment-order-domain
mvn clean install -q
cd ..

echo "--------------------------------------------"
echo " COMPILANDO MODULO: payment.order.application"
echo "--------------------------------------------"
cd payment-order-application
mvn clean install -q
cd ..

echo "--------------------------------------------"
echo " COMPILANDO MODULO: payment-order-infrastructure"
echo "--------------------------------------------"
cd payment-order-infrastructure
mvn clean package -DskipTests -q

echo "--------------------------------------------"
echo " LEVANTANDO DOCKER (servicio + postgres)"
echo "--------------------------------------------"
docker-compose down --remove-orphans
docker-compose up --build -d

echo "--------------------------------------------"
echo " APLICACIÓN LEVANTADA EXITOSAMENTE!"
echo " API RUNNING IN: http://localhost:8080"
echo " POSTGRES: localhost:5432"
echo "--------------------------------------------"