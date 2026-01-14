package org.example;
import example.dummy.*;

public class Main {
    public static void main(String[] args) {
        SimpleOuterClass.Simple message = SimpleOuterClass.Simple.newBuilder()
                .setId(42)
                .setName("Test Name")
                .setIsSimple(true)
                .addAllSimpleList(java.util.Arrays.asList(1, 2, 3, 4, 5))
                .build();

        System.out.println(message);
    }
}