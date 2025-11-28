package hcom.example.gateway.config;


import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RootConfig {
    @Value("${service.user.url}")

    private String USER_URL;
    @Value("${service.car.url}")
    private String CAR_URL;

    @Bean
    public RouteLocator routeLocator(RouteLocatorBuilder e) {
        return e.routes()
                .route("user", (r) -> r.path("api/v1/user/**").uri(USER_URL))
                  .route("car", (r) -> r.path("api/v1/car/**").uri(CAR_URL)).build();

    }
}
