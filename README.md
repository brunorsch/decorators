# decorators
A simple experiment showing an idiomatic, minimal decorator pattern implementation in pure Java.

This small library provides a lightweight way to wrap a main operation with any number of functional "decorators" (pre/post behavior) using Java's Function type.

Features
- Tiny, zero-dependency API (single functional interface + chain builder).
- Works with any Function<I, O> as the main operation and decorators.
- Deterministic ordering: decorators are applied in the order they are declared.

## Quickstart

1. Build the project with Gradle:

```bash
./gradlew build
```

2. Run the example Main program (uses the compiled classes produced by the Gradle build):

```bash
java -cp build/classes/java/main io.github.brunorsch.decorators.example.MainProgram
```

(You can also import the project in your IDE and run `io.github.brunorsch.decorators.example.MainProgram`.)

## How it works (API)

- `Decorator<I, O>` Interface
  - A functional interface with a single method: `Function<I, O> decorate(Function<I, O> delegate)`.
  - Implementations return a new Function that wraps the provided delegate, adding pre/post behavior.

- `DecoratorChain` class
  - Create a chain with `DecoratorChain.create(mainDelegate)` where `mainDelegate` is the core Function to execute.
  - Add decorators with `.decorate(decorator)` (returns the same chain for fluent calls).
  - Execute the whole chain with `.apply(input)` which returns the main delegate's result.

### Quick usage example:
```java
var result = DecoratorChain.create(new MyUseCase())
    .decorate(new LogDecorator())
    .decorate(new CheckPermissionDecorator())
    .apply("input-string");
```

### Important notes
- The chain preserves the logical order of decorators: the first `.decorate(...)` call becomes the outermost wrapper executed first.
- The API works with any `Function<I, O>` types — you can use different input/output types as needed.

## License
This experiment is licensed under the MIT License. 
Feel free to use and modify it as you wish!