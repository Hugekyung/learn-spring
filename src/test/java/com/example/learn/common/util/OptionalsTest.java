package com.example.learn.common.util;

import com.example.learn.common.error.BusinessException;
import com.example.learn.common.error.ErrorCode;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.assertj.core.api.Assertions.*;

class OptionalsTest {

    @Test
    void orThrow_returnsValue_orThrowsBusiness() {
        String v = Optionals.orThrow(Optional.of("ok"), ErrorCode.NOT_FOUND, "missing");
        assertThat(v).isEqualTo("ok");

        assertThatThrownBy(() -> Optionals.orThrow(Optional.empty(), ErrorCode.NOT_FOUND, "nope"))
                .isInstanceOf(BusinessException.class)
                .hasMessage("nope");
    }
}

