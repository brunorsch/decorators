package io.github.brunorsch.decorators.example;

import java.util.function.Function;

import br.dev.brunorsch.decorators.Decorator;

public class LogDecorator implements Decorator<String, Void> {
    @Override
    public Function<String, Void> decorate(final Function<String, Void> delegate) {
        return (input) -> {
            System.out.printf("New operation: [%s]\n", input);
            var result = delegate.apply(input);
            System.out.println("Operation finished");
            return result;
        };
    }
}
