////package com.gatewayapp.config;
////
////import org.springframework.cloud.gateway.route.RouteLocator;
////import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
////import org.springframework.context.annotation.Bean;
////import org.springframework.context.annotation.Configuration;
////
////@Configuration
////public class RouteConfig {
////
////    @Bean
////    public RouteLocator customRoutes(RouteLocatorBuilder builder) {
////        return builder.routes()
////                // INVENTORY SERVICE ROUTE
////                .route("inventory-service", r -> r.path("/ShoppingApp/inventoryMs/**")
////                        .filters(f -> f.rewritePath("/ShoppingApp/inventoryMs/(?<segment>.*)", "/OMS/inventoryApi/${segment}")
////                                .addResponseHeader("Access-Control-Allow-Origin", "*")
////                                .circuitBreaker(config -> config.setName("inventoryCircuitBreaker")
////                                        .setFallbackUri("forward:/contactSupport")))
////                        .uri("http://localhost:8090"))
////
////                // ORDER SERVICE ROUTE
////                .route("order-service", r -> r.path("/ShoppingApp/orderMs/**")
////                        .filters(f -> f.rewritePath("/ShoppingApp/orderMs/(?<segment>.*)", "/OMS/orderApi/${segment}")
////                                .circuitBreaker(config -> config.setName("orderCircuitBreaker")
////                                        .setFallbackUri("forward:/contactSupport")))
////                        .uri("http://localhost:8070"))
////
////                // PRODUCT SERVICE ROUTE
////                .route("product-service", r -> r.path("/ShoppingApp/productMs/**")
////                        .filters(f -> f.rewritePath("/ShoppingApp/productMs/(?<segment>.*)", "/OMS/productApi/${segment}")
////                                .circuitBreaker(config -> config.setName("productCircuitBreaker")
////                                        .setFallbackUri("forward:/contactSupport")))
////                        .uri("http://localhost:8080"))
////                .route("product-service-swagger", r -> r.path("/aggregate/product-service/v3/api-docs")
////                        .uri("http://localhost:8080/v3/api-docs"))
////
////                .route("order-service-swagger", r -> r.path("/aggregate/order-service/v3/api-docs")
////                        .uri("http://localhost:8081/v3/api-docs"))
////
////                .route("inventory-service-swagger", r -> r.path("/aggregate/inventory-service/v3/api-docs")
////                        .uri("http://localhost:8082/v3/api-docs"))
////
////                .build();
////    }
////}
//package com.gatewayapp.config;
//
//import org.springframework.cloud.gateway.route.RouteLocator;
//import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//
//
//
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.web.reactive.function.server.RequestPredicates;
//import org.springframework.web.reactive.function.server.RouterFunction;
//import org.springframework.web.reactive.function.server.ServerResponse;
//import org.springframework.web.reactive.function.server.RouterFunctions;
//import static org.springframework.web.reactive.function.server.RouterFunctions.route;
//import org.springframework.cloud.gateway.route.RouteLocator;
//import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//
//import java.net.URI;
//
//@Configuration
//public class RouteConfig {
//
//    @Bean
//    public RouteLocator customRoutes(RouteLocatorBuilder builder) {
//        return builder.routes()
//                // INVENTORY SERVICE ROUTE
//                .route("inventory-service", r -> r.path("/ShoppingApp/inventoryMs/**")
//                        .filters(f -> f.rewritePath("/ShoppingApp/inventoryMs/(?<segment>.*)", "/OMS/inventoryApi/${segment}")
//                                .addResponseHeader("Access-Control-Allow-Origin", "*")
//                                .circuitBreaker(config -> config.setName("inventoryCircuitBreaker")
//                                        .setFallbackUri("forward:/contactSupport")))
//                        .uri("http://localhost:8090"))
//
//                // ORDER SERVICE ROUTE
//                .route("order-service", r -> r.path("/ShoppingApp/orderMs/**")
//                        .filters(f -> f.rewritePath("/ShoppingApp/orderMs/(?<segment>.*)", "/OMS/orderApi/${segment}")
//                                .circuitBreaker(config -> config.setName("orderCircuitBreaker")
//                                        .setFallbackUri("forward:/contactSupport")))
//                        .uri("http://localhost:8070"))
//
//                // PRODUCT SERVICE ROUTE
//                .route("product-service", r -> r.path("/ShoppingApp/productMs/**")
//                        .filters(f -> f.rewritePath("/ShoppingApp/productMs/(?<segment>.*)", "/OMS/productApi/${segment}")
//                                .circuitBreaker(config -> config.setName("productCircuitBreaker")
//                                        .setFallbackUri("forward:/contactSupport")))
//                        .uri("http://localhost:8080"))
//                .build();
//    }
//    @Bean
//    public RouterFunction<ServerResponse> inventoryServiceSwaggerRoute() {
//        return GatewayRouterFunctions.route("inventory_service_swagger")
//                .route(RequestPredicates.path("/aggregate/inventory-service/v3/api-docs"),
//                        HandlerFunctions.http("http://localhost:8082"))
//                .filter(setPath("/v3/api-docs"))
//                .build();
//    }
//
//}
//
//
package com.gatewayapp.config;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RouteConfig {

    @Bean
    public RouteLocator customRoutes(RouteLocatorBuilder builder) {
        return builder.routes()
                // INVENTORY SERVICE ROUTE
                .route("inventory-service", r -> r.path("/ShoppingApp/inventoryMs/**")
                        .filters(f -> f.rewritePath("/ShoppingApp/inventoryMs/(?<segment>.*)", "/OMS/inventoryApi/${segment}")
                                .addResponseHeader("Access-Control-Allow-Origin", "*")
                                .circuitBreaker(config -> config.setName("inventoryCircuitBreaker")
                                        .setFallbackUri("forward:/contactSupport")) )
                        .uri("http://localhost:8090"))

                // ORDER SERVICE ROUTE
                .route("order-service", r -> r.path("/ShoppingApp/orderMs/**")
                        .filters(f -> f.rewritePath("/ShoppingApp/orderMs/(?<segment>.*)", "/OMS/orderApi/${segment}")
                                .circuitBreaker(config -> config.setName("orderCircuitBreaker")
                                        .setFallbackUri("forward:/contactSupport")) )
                        .uri("http://localhost:8070"))

                // PRODUCT SERVICE ROUTE
                .route("product-service", r -> r.path("/ShoppingApp/productMs/**")
                        .filters(f -> f.rewritePath("/ShoppingApp/productMs/(?<segment>.*)", "/OMS/productApi/${segment}")
                                .circuitBreaker(config -> config.setName("productCircuitBreaker")
                                        .setFallbackUri("forward:/contactSupport")) )
                        .uri("http://localhost:8080"))

                .build();
    }
}

