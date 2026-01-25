package com.example.learn.di;

import com.example.learn.common.api.ApiResponse;
import com.example.learn.di.configdemo.Counter;
import com.example.learn.di.configdemo.UsesCounter;
import com.example.learn.di.multi.FormatServiceDefault;
import com.example.learn.di.multi.FormatServiceUpper;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/di")
public class DiDemoController {
    private final UsesCounter proxiedUsesCounter;
    private final Counter proxiedCounter;
    private final UsesCounter liteUsesCounter;
    private final Counter liteCounter;
    private final FormatServiceDefault formatServiceDefault;
    private final FormatServiceUpper formatServiceUpper;

    public DiDemoController(
            @Qualifier("proxiedUsesCounter") UsesCounter proxiedUsesCounter,
            @Qualifier("proxiedCounter") Counter proxiedCounter,
            @Qualifier("liteUsesCounter") UsesCounter liteUsesCounter,
            @Qualifier("liteCounter") Counter liteCounter,
            FormatServiceDefault formatServiceDefault,
            FormatServiceUpper formatServiceUpper
    ) {
        this.proxiedUsesCounter = proxiedUsesCounter;
        this.proxiedCounter = proxiedCounter;
        this.liteUsesCounter = liteUsesCounter;
        this.liteCounter = liteCounter;
        this.formatServiceDefault = formatServiceDefault;
        this.formatServiceUpper = formatServiceUpper;
    }

    @GetMapping("/config")
    public ApiResponse<Map<String, Object>> configProxyDemo() {
        boolean proxiedSame = proxiedUsesCounter.getCounter().getId().equals(proxiedCounter.getId());
        boolean liteSame = liteUsesCounter.getCounter().getId().equals(liteCounter.getId());
        return ApiResponse.success(Map.of(
                "proxiedSameInstance", proxiedSame,
                "proxiedCounterId", proxiedCounter.getId(),
                "proxiedUsesCounterId", proxiedUsesCounter.getCounter().getId(),
                "liteSameInstance", liteSame,
                "liteCounterId", liteCounter.getId(),
                "liteUsesCounterId", liteUsesCounter.getCounter().getId()
        ));
    }

    @GetMapping("/format/default")
    public ApiResponse<Map<String, String>> formatDefault(@RequestParam String text) {
        return ApiResponse.success(Map.of("result", formatServiceDefault.format(text)));
    }

    @GetMapping("/format/upper")
    public ApiResponse<Map<String, String>> formatUpper(@RequestParam String text) {
        return ApiResponse.success(Map.of("result", formatServiceUpper.format(text)));
    }
}

