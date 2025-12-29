package io.github.brunorsch.decorators.example;

import java.util.function.Function;

import br.dev.brunorsch.decorators.Decorator;

public class CheckPermissionDecorator implements Decorator<String, Void> {

    @Override
    public Function<String, Void> decorate(final Function<String, Void> delegate) {
        return input -> {
            System.out.printf("Checking permission for [%s]\n", input);
            System.out.println("Access granted");
            return delegate.apply(input);
        };
    }
}
