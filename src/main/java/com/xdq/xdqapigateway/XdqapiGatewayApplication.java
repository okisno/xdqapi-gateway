package com.xdq.xdqapigateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class XdqapiGatewayApplication {

    public static void main(String[] args) {
        SpringApplication.run(XdqapiGatewayApplication.class, args);
    }

    @Bean
    public RouteLocator customRouteLocator(RouteLocatorBuilder builder) {
        return builder.routes()
                .route("tobaidu", r -> r.path("/baidu")
                        .uri("https://www.baidu.com/"))
                .route("toxdq", r -> r.path("/api")
                        .uri("http://8.141.21.113/questions"))
                .build();
    }


}
