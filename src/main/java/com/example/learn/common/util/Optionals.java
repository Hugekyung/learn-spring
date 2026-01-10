package com.example.learn.common.util;

import com.example.learn.common.error.BusinessException;
import com.example.learn.common.error.ErrorCode;
import org.slf4j.Logger;

import java.util.Optional;
import java.util.function.Supplier;

public final class Optionals {
    private Optionals() {}

    public static <T> T orThrow(Optional<T> opt, ErrorCode code, String message) {
        return opt.orElseThrow(() -> new BusinessException(code, message));
    }

    public static <T> T orElseLog(Optional<T> opt, Supplier<T> fallback, Logger log, String warnMessage) {
        return opt.orElseGet(() -> {
            if (log != null && warnMessage != null) {
                log.warn(warnMessage);
            }
            return fallback.get();
        });
    }
}

