package com.coldchain.storage.platform.shared.application;

import java.util.Objects;
import java.util.function.Function;

public sealed interface Result<T> permits Result.Success, Result.Failure {
    record Success<T>(T value) implements Result<T> {}
    record Failure<T>(int status, String message, Throwable cause) implements Result<T> {}
    static <T> Result<T> success(T value) { return new Success<>(value); }
    static <T> Result<T> failure(int status, String message, Throwable cause) { return new Failure<>(status, message, cause); }
    default boolean isSuccess() { return this instanceof Success<?>; }
    default T valueOrThrow() { if (this instanceof Success<T> s) return s.value(); throw new IllegalStateException("Result is a failure"); }
    default <R> Result<R> map(Function<T,R> mapper) {
        Objects.requireNonNull(mapper);
        if (this instanceof Success<?> success) {
            @SuppressWarnings("unchecked") T value=(T) success.value();
            return success(mapper.apply(value));
        }
        Failure<?> failure=(Failure<?>) this;
        return failure(failure.status(),failure.message(),failure.cause());
    }
}
