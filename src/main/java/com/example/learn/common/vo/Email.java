package com.example.learn.common.vo;

import java.util.Objects;
import java.util.regex.Pattern;

/**
 * Simple immutable Value Object for email.
 * Normalizes value (trim + lower-case) and implements equals/hashCode by value.
 */
public final class Email {
    private static final Pattern SIMPLE_PATTERN = Pattern.compile("^[A-Z0-9._%+-]+@[A-Z0-9.-]+\\.[A-Z]{2,}$", Pattern.CASE_INSENSITIVE);

    private final String value;

    private Email(String value) {
        this.value = value;
    }

    public static Email of(String raw) {
        if (raw == null) throw new IllegalArgumentException("email cannot be null");
        String normalized = raw.trim().toLowerCase();
        if (normalized.isEmpty() || !SIMPLE_PATTERN.matcher(normalized).matches()) {
            throw new IllegalArgumentException("invalid email: " + raw);
        }
        return new Email(normalized);
    }

    public String value() { return value; }

    public String domain() {
        return value.substring(value.indexOf('@') + 1);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Email email)) return false;
        return value.equals(email.value);
    }

    @Override
    public int hashCode() {
        return Objects.hash(value);
    }

    @Override
    public String toString() {
        return value;
    }
}

