package br.dev.brunorsch.decorators;

import java.util.function.Function;

@FunctionalInterface
public interface Decorator<I, O> {
    Function<I, O> decorate(Function<I, O> delegate);
}
