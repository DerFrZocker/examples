package de.derfrzocker.example.multiproject.classforname.lib;

public class ClassForNameLib {

    public static void callClassForName(String className) throws ClassNotFoundException {
        Class.forName(className);
    }
}
