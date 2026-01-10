package com.example.learn.hello;

import com.example.learn.common.api.ApiResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/hello")
public class HelloController {
    private static final Logger log = LoggerFactory.getLogger(HelloController.class);
    private final HelloService helloService;

    public HelloController(HelloService helloService) {
        this.helloService = helloService;
    }

    @GetMapping("v1")
    public ApiResponse<Map<String, String>> hello(@RequestParam(value = "name", required = false) String name) {
        String message = helloService.greet(name);
        return ApiResponse.success(Map.of("result", message));
    }

    @GetMapping("v2")
    public ApiResponse<GreetingResponse> hellov2(@RequestParam(value = "name", required = false) String name) {
        String message = helloService.greet(name);
        return ApiResponse.success(new GreetingResponse(message));
    }

    public record GreetingResponse(String message) {}
}

