# Spring Boot + Eureka Classroom Demo (No Database)

## Import in Eclipse
1. Extract `eureka-demo.zip`.
2. Open Eclipse -> **File > Import > Maven > Existing Maven Projects**.
3. Browse to the extracted `eureka-demo` folder and click **Finish**.
   - Eclipse will import `eureka-server`, `product-service`, and `order-service` automatically.

## Run Order
1. Run `EurekaServerApplication.java` (Port **8761**) -> Open `http://localhost:8761`
2. Run `ProductServiceApplication.java` (Port **8081**)
3. Run `OrderServiceApplication.java` (Port **8082**)
4. Refresh `http://localhost:8761` to see `PRODUCT-SERVICE` and `ORDER-SERVICE` registered.
5. Open `http://localhost:8082/order` in your browser or Postman.
