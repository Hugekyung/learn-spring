package com.example.learn.hello;

import com.example.learn.common.api.ApiResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/hello")
public class HelloController {
    private final HelloService helloService;

    public HelloController(HelloService helloService) {
        this.helloService = helloService;
    }

    @GetMapping
    public ApiResponse<GreetingResponse> hello(@RequestParam(value = "name", required = false) String name) {
        String message = helloService.greet(name);
        return ApiResponse.success(new GreetingResponse(message));
    }

    public record GreetingResponse(String message) {}
}

