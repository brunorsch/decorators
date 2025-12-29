package io.github.brunorsch.decorators.example;

import java.util.function.Function;

import br.dev.brunorsch.decorators.DecoratorChain;

public class MainEntrypoint implements Function<String, Void> {

    public void execute(String input) {
        DecoratorChain.create(this)
            .decorate(new LogDecorator())
            .decorate(new CheckPermissionDecorator())
            .apply(input);
    }

    @Override
    public Void apply(final String s) {
        System.out.println("Main operation: " + s);
        return null;
    }
}
