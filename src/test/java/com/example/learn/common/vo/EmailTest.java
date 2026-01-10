package com.example.learn.common.vo;

import org.junit.jupiter.api.Test;

import java.util.HashSet;

import static org.assertj.core.api.Assertions.*;

class EmailTest {

    @Test
    void equality_byValue_normalized() {
        var e1 = Email.of("User@Example.com");
        var e2 = Email.of(" user@example.com ");
        assertThat(e1).isEqualTo(e2);
        var set = new HashSet<Email>();
        set.add(e1);
        set.add(e2);
        assertThat(set).hasSize(1);
        assertThat(e1.domain()).isEqualTo("example.com");
    }

    @Test
    void invalid_input_throws() {
        assertThatThrownBy(() -> Email.of("not-an-email"))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> Email.of(""))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> Email.of(null))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
