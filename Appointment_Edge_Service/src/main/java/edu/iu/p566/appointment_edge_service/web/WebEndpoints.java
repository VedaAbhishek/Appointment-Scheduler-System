package edu.iu.p566.appointment_edge_service.web;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpStatus;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.RouterFunctions;
import org.springframework.web.reactive.function.server.ServerResponse;

import java.time.Instant;
import java.util.Map;

@Configuration
public class WebEndpoints {

    @Bean
    public RouterFunction<ServerResponse> routerFunction() {
        return RouterFunctions.route()
                // User Service Fallbacks
                .GET("/user-service-fallback", request -> ServerResponse.ok()
                        .bodyValue(createFallbackResponse("User Service", "GET")))
                .POST("/user-service-fallback", request -> ServerResponse.status(HttpStatus.SERVICE_UNAVAILABLE)
                        .bodyValue(createFallbackResponse("User Service", "POST")))

                // Appointment Service Fallbacks
                .GET("/appointment-service-fallback", request -> ServerResponse.ok()
                        .bodyValue(createFallbackResponse("Appointment Service", "GET")))
                .POST("/appointment-service-fallback", request -> ServerResponse.status(HttpStatus.SERVICE_UNAVAILABLE)
                        .bodyValue(createFallbackResponse("Appointment Service", "POST")))

                // Group Service Fallbacks
                .GET("/group-service-fallback", request -> ServerResponse.ok()
                        .bodyValue(createFallbackResponse("Group Service", "GET")))
                .POST("/group-service-fallback", request -> ServerResponse.status(HttpStatus.SERVICE_UNAVAILABLE)
                        .bodyValue(createFallbackResponse("Group Service", "POST")))

                // Notification Service Fallbacks
                .GET("/notification-service-fallback", request -> ServerResponse.ok()
                        .bodyValue(createFallbackResponse("Notification Service", "GET")))
                .POST("/notification-service-fallback", request -> ServerResponse.status(HttpStatus.SERVICE_UNAVAILABLE)
                        .bodyValue(createFallbackResponse("Notification Service", "POST")))

                // Scheduler Service Fallbacks
                .GET("/scheduler-service-fallback", request -> ServerResponse.ok()
                        .bodyValue(createFallbackResponse("Scheduler Service", "GET")))
                .POST("/scheduler-service-fallback", request -> ServerResponse.status(HttpStatus.SERVICE_UNAVAILABLE)
                        .bodyValue(createFallbackResponse("Scheduler Service", "POST")))

                .build();
    }

    private Map<String, Object> createFallbackResponse(String serviceName, String method) {
        return Map.of(
                "message", serviceName + " is currently unavailable. Please try again later.",
                "service", serviceName,
                "method", method,
                "timestamp", Instant.now().toString(),
                "status", method.equals("GET") ? "degraded" : "unavailable");
    }
}
