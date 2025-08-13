package cn.iocoder.yudao.gateway.filter.logging;

import jakarta.annotation.PostConstruct;
import org.springframework.cloud.gateway.route.RouteDefinition;
import org.springframework.cloud.gateway.route.RouteDefinitionLocator;
import org.springframework.context.annotation.Configuration;


import java.util.List;

@Configuration
public class GatewayRouteLogger {

    private final RouteDefinitionLocator locator;

    public GatewayRouteLogger(RouteDefinitionLocator locator) {
        this.locator = locator;
    }

    @PostConstruct
    public void logRoutes() {
        locator.getRouteDefinitions().collectList().subscribe(routes -> {
            System.out.println("------ Registered Routes ------");
            for (RouteDefinition route : routes) {
                System.out.println(route.getId() + " -> " + route.getUri());
                route.getPredicates().forEach(p -> System.out.println("  Predicate: " + p));
                route.getFilters().forEach(f -> System.out.println("  Filter: " + f));
            }
            System.out.println("-------------------------------");
        });
    }
}
