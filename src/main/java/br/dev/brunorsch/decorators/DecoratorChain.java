package br.dev.brunorsch.decorators;

import static java.util.Objects.requireNonNull;

import java.util.ArrayDeque;
import java.util.function.Function;

public class DecoratorChain<M extends Function<I, O>, I, O> {
    private final M mainDelegate;
    private final ArrayDeque<Decorator<I, O>> pipeline;

    private DecoratorChain(final M mainDelegate) {
        requireNonNull(mainDelegate, "Main delegate cannot be null");

        this.mainDelegate = mainDelegate;
        pipeline = new ArrayDeque<>();
    }


    public static <M extends Function<I, O>, I, O> DecoratorChain<M, I, O> create(M mainDelegate) {
        return new DecoratorChain<>(mainDelegate);
    }

    public DecoratorChain<M, I, O> decorate(Decorator<I, O> decorator) {
        pipeline.push(decorator);
        return this;
    }

    public O apply(I input) {
        var pipelineToApply = pipeline.clone();

        var currentInChain = pipelineToApply.pop().decorate(mainDelegate);

        while (!pipelineToApply.isEmpty()) {
            currentInChain = pipelineToApply.pop().decorate(currentInChain);
        }

        return currentInChain.apply(input);
    }
}
