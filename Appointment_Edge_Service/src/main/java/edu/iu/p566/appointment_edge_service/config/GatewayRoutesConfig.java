package edu.iu.p566.appointment_edge_service.config;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GatewayRoutesConfig {

    @Bean
    public RouteLocator customRoutes(RouteLocatorBuilder builder) {
        return builder.routes()

                // USER SERVICE
                .route("user-service", r -> r.path("/api/users/**")
                        // apply lightweight filters: keep path as-is and add debug header
                        .filters(f -> f.stripPrefix(0)
                                .addRequestHeader("X-Edge-Request", "user-service")
                                // add circuit breaker that forwards to the gateway fallback endpoint
                                .circuitBreaker(c -> c.setName("userCB")
                                        .setFallbackUri("forward:/user-service-fallback")))
                        .uri("http://user-service.appointment-scheduler.svc.cluster.local:8081"))

                // APPOINTMENT SERVICE
                .route("appointment-service", r -> r.path("/api/appointments/**")
                        .filters(f -> f.stripPrefix(0)
                                .addRequestHeader("X-Edge-Request", "appointment-service")
                                .circuitBreaker(c -> c.setName("appointmentCB")
                                        .setFallbackUri("forward:/appointment-service-fallback")))
                        .uri("http://appointment-service.appointment-scheduler.svc.cluster.local:8087"))

                // GROUP SERVICE
                .route("group-service", r -> r.path("/api/groups/**")
                        .filters(f -> f.stripPrefix(0)
                                .addRequestHeader("X-Edge-Request", "group-service")
                                .circuitBreaker(c -> c.setName("groupCB")
                                        .setFallbackUri("forward:/group-service-fallback")))
                        .uri("http://group-service.appointment-scheduler.svc.cluster.local:8080"))

                // GROUP APPOINTMENTS (part of Group Service)
                .route("group-appointments", r -> r.path("/api/groupappointments/**")
                        .filters(f -> f.stripPrefix(0)
                                .addRequestHeader("X-Edge-Request", "group-service")
                                .circuitBreaker(c -> c.setName("groupCB")
                                        .setFallbackUri("forward:/group-service-fallback")))
                        .uri("http://group-service.appointment-scheduler.svc.cluster.local:8080"))

                // GROUP MEMBERS (part of Group Service)
                .route("group-members", r -> r.path("/api/groupmembers/**")
                        .filters(f -> f.stripPrefix(0)
                                .addRequestHeader("X-Edge-Request", "group-service")
                                .circuitBreaker(c -> c.setName("groupCB")
                                        .setFallbackUri("forward:/group-service-fallback")))
                        .uri("http://group-service.appointment-scheduler.svc.cluster.local:8080"))

                // SCHEDULER SERVICE
                .route("scheduler-service", r -> r.path("/api/scheduler/**")
                        .filters(f -> f.stripPrefix(0)
                                .addRequestHeader("X-Edge-Request", "scheduler-service")
                                .circuitBreaker(c -> c.setName("schedulerCB")
                                        .setFallbackUri("forward:/scheduler-service-fallback")))
                        .uri("http://scheduler-service.appointment-scheduler.svc.cluster.local:8085"))

                // NOTIFICATION SERVICE
                .route("notification-service", r -> r.path("/api/notifications/**")
                        .filters(f -> f.stripPrefix(0)
                                .addRequestHeader("X-Edge-Request", "notification-service")
                                .circuitBreaker(c -> c.setName("notificationCB")
                                        .setFallbackUri("forward:/notification-service-fallback")))
                        .uri("http://localhost:8082"))

                // CONFIG SERVICE (Spring Cloud Config, if used)
                .route("config-service", r -> r.path("/config/**")
                        .filters(f -> f.stripPrefix(0)
                                .addRequestHeader("X-Edge-Request", "config-service")
                                .circuitBreaker(c -> c.setName("configCB")
                                        .setFallbackUri("forward:/config-service-fallback")))
                        .uri("http://localhost:8888"))

                .build();
    }
}
