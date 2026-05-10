package de.derfrzocker.example.multiproject.consuming;

public class ClassForNameConsuming {

    public static void callClassForName(String className) throws ClassNotFoundException {
        Class.forName(className);
    }
}
