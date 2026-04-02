package com.example.gateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
@EnableDiscoveryClient
public class GatewayApplication {

	public static void main(String[] args) {
		SpringApplication.run(GatewayApplication.class, args);
	}

	@Bean
    public RouteLocator myRoutes(RouteLocatorBuilder builder) {
        return builder.routes()
            .route("rota-pecas", p -> p
                .path("/pecas/**") // Captura tudo que começa com /pecas
                .uri("lb://pecas")) // Redireciona usando o Eureka
            .route("rota-clientes", p -> p
                .path("/clientes/**")
                .uri("lb://clientes"))
            .route("rota-representantes", p -> p
                .path("/representantes/**")
                .uri("lb://representantes"))
            .build();
    }
}	


