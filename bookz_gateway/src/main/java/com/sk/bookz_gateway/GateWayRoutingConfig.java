package com.sk.bookz_gateway;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GateWayRoutingConfig {

    @Bean
    public RouteLocator routeLocator(RouteLocatorBuilder builder) {
        return builder.routes()
                .route("bookz-catalog", req -> req
                        .path("/books/**")
                                .uri("lb://bookz-catalog")
                )
                .route(
                        "bookz-customer", req-> req
                                .path("/customer/**")
                                .uri("lb://bookz-customer")
                )
                .route(
                        "bookz-inventory", req-> req
                                .path("/inventory/**")
                                .uri("lb://bookz-inventory")
                )
                .build();
    }
}
