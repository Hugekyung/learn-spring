package com.example.learn.common.result;

import com.example.learn.common.error.BusinessException;
import com.example.learn.common.error.ErrorCode;
import org.junit.jupiter.api.Test;

import java.util.Optional;
import java.util.concurrent.atomic.AtomicBoolean;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ResultTest {

    @Test
    void success_map_flatMap() {
        var r = Result.success(2)
                .map(n -> n * 2)
                .flatMap(n -> Result.success(n + 1));

        assertThat(r.isSuccess()).isTrue();
        assertThat(r.get()).isEqualTo(5);
    }

    @Test
    void failure_shortCircuits() {
        AtomicBoolean mapped = new AtomicBoolean(false);
        var r = Result.<Integer>failure(ErrorCode.NOT_FOUND, "no value").map(n -> {
            mapped.set(true);
            return n * 2;
        });
        assertThat(r.isFailure()).isTrue();
        assertThat(mapped.get()).isFalse();
        assertThat(r.getOrElse(42)).isEqualTo(42);
    }

    @Test
    void fromOptional_and_orThrow() {
        var s = Result.fromOptional(Optional.of("ok"), ErrorCode.NOT_FOUND, "missing");
        assertThat(s.isSuccess()).isTrue();
        assertThat(s.get()).isEqualTo("ok");

        var f = Result.fromOptional(Optional.<String>empty(), ErrorCode.NOT_FOUND, "not found");
        assertThat(f.isFailure()).isTrue();
        assertThatThrownBy(f::orThrow)
                .isInstanceOf(BusinessException.class)
                .hasMessage("not found");
    }

    @Test
    void callbacks_onSuccess_onFailure() {
        AtomicBoolean ok = new AtomicBoolean(false);
        AtomicBoolean bad = new AtomicBoolean(false);

        Result.success("x").onSuccess(v -> ok.set(true)).onFailure(e -> bad.set(true));
        assertThat(ok.get()).isTrue();
        assertThat(bad.get()).isFalse();

        ok.set(false); bad.set(false);
        Result.<String>failure(ErrorCode.BUSINESS_ERROR, "boom").onSuccess(v -> ok.set(true)).onFailure(e -> bad.set(true));
        assertThat(ok.get()).isFalse();
        assertThat(bad.get()).isTrue();
    }
}

