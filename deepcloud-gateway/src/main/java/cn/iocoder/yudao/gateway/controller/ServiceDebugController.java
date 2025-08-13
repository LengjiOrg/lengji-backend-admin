package cn.iocoder.yudao.gateway.controller;

import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.discovery.ReactiveDiscoveryClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

@RestController
public class ServiceDebugController {

    private final ReactiveDiscoveryClient discoveryClient;

    public ServiceDebugController(ReactiveDiscoveryClient discoveryClient) {
        this.discoveryClient = discoveryClient;
    }

    @GetMapping("/debug/instances/pss-server")
    public Flux<ServiceInstance> getInstances() {
        return discoveryClient.getInstances("pss-server");
    }
}

