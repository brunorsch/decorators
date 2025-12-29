package io.github.brunorsch.decorators.example;


public class MainProgram {

    public static void main(String[] args) {
        MainEntrypoint mainEntrypoint = new MainEntrypoint();
        mainEntrypoint.execute("test");
        mainEntrypoint.execute("second test");
    }
}
