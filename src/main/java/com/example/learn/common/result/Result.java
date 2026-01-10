package com.example.learn.common.result;

import com.example.learn.common.error.BusinessException;
import com.example.learn.common.error.ErrorCode;

import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;

/**
 * Lightweight Result type to model success/failure without throwing exceptions.
 * Provides mapping/composition helpers and interop with Optional and BusinessException.
 */
public sealed interface Result<T> permits Result.Success, Result.Failure {
    boolean isSuccess();

    default boolean isFailure() {
        return !isSuccess();
    }

    /**
     * Returns the success value or throws if this is a failure.
     */
    T get();

    /**
     * Returns failure detail if this is a failure, else null.
     */
    Error error();

    default <U> Result<U> map(Function<? super T, ? extends U> mapper) {
        Objects.requireNonNull(mapper);
        if (isSuccess()) {
            return success(mapper.apply(get()));
        }
        return failure(error().code(), error().message());
    }

    default <U> Result<U> flatMap(Function<? super T, Result<U>> mapper) {
        Objects.requireNonNull(mapper);
        if (isSuccess()) {
            return Objects.requireNonNull(mapper.apply(get()));
        }
        return failure(error().code(), error().message());
    }

    default Result<T> onSuccess(Consumer<? super T> consumer) {
        Objects.requireNonNull(consumer);
        if (isSuccess()) consumer.accept(get());
        return this;
    }

    default Result<T> onFailure(Consumer<? super Error> consumer) {
        Objects.requireNonNull(consumer);
        if (isFailure()) consumer.accept(error());
        return this;
    }

    default T getOrElse(T other) {
        return isSuccess() ? get() : other;
    }

    default T getOrElseGet(Supplier<? extends T> supplier) {
        return isSuccess() ? get() : supplier.get();
    }

    /**
     * Throws BusinessException when failure, otherwise returns value.
     */
    default T orThrow() {
        if (isSuccess()) return get();
        var e = error();
        throw new BusinessException(e.code(), e.message());
    }

    static <T> Result<T> success(T value) {
        return new Success<>(value);
    }

    static <T> Result<T> failure(ErrorCode code, String message) {
        return new Failure<>(new Error(code, message));
    }

    static <T> Result<T> fromOptional(Optional<T> opt, ErrorCode code, String message) {
        Objects.requireNonNull(opt);
        return opt.<Result<T>>map(Result::success)
                .orElseGet(() -> failure(code, message));
    }

    record Success<T>(T value) implements Result<T> {
        @Override
        public boolean isSuccess() { return true; }

        @Override
        public T get() { return value; }

        @Override
        public Error error() { return null; }
    }

    record Failure<T>(Error error) implements Result<T> {
        public Failure {
            Objects.requireNonNull(error);
        }

        @Override
        public boolean isSuccess() { return false; }

        @Override
        public T get() { throw new NoSuchElementException("No value present for failure: " + error.code()); }

        @Override
        public Error error() { return error; }
    }

    /**
     * Error payload for failures.
     */
    record Error(ErrorCode code, String message) {
        public Error {
            Objects.requireNonNull(code);
            Objects.requireNonNull(message);
        }
    }
}

