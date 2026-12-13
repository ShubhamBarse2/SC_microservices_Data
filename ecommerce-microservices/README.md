# E-Commerce Microservices Platform (Eclipse Ready)

Multi-module Maven + Spring Boot + Spring Cloud microservices application:
- **service-registry** (Eureka Server - Port 8761)
- **api-gateway** (Spring Cloud Gateway - Port 8080)
- **customer-service** (Customers CRUD + REST API - Port 8081)
- **product-service** (Products & Inventory CRUD + Stock Reserve/Release - Port 8082)
- **payment-service** (Payments Processing & Lookup - Port 8083)
- **order-service** (Orders Orchestration via OpenFeign - Port 8084)

## Import into Eclipse IDE
1. Extract `ecommerce-microservices-eclipse.zip` to a folder.
2. In Eclipse: **File -> Import... -> Maven -> Existing Maven Projects**.
3. Select the extracted `ecommerce-microservices` folder and click **Finish**.
4. Run `ServiceRegistryApplication` first, then the remaining services.
