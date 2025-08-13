package cn.iocoder.yudao.gateway.controller;

import org.springframework.cloud.gateway.route.RouteDefinition;
import org.springframework.cloud.gateway.route.RouteDefinitionLocator;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

import java.util.List;

@RestController
public class RouteDebugController {

    private final RouteDefinitionLocator locator;

    public RouteDebugController(RouteDefinitionLocator locator) {
        this.locator = locator;
    }

    @GetMapping("/debug/routes")
    public Mono<List<RouteDefinition>> getRoutes() {
        return locator.getRouteDefinitions().collectList();
    }
}
