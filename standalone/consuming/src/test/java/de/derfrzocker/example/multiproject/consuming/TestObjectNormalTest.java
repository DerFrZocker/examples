package de.derfrzocker.example.multiproject.consuming;

import de.derfrzocker.example.multiproject.classforname.lib.ClassForNameLib;
import de.derfrzocker.example.multiproject.classforname.lib.LibTestObject;
import org.junit.jupiter.api.Test;

class TestObjectNormalTest {

    @Test
    void workingTest() throws ClassNotFoundException {
        ClassForNameLib.callClassForName(TestObject.class.getName());
    }

    @Test
    void otherWorkingTest() throws ClassNotFoundException {
        ClassForNameLib.callClassForName(LibTestObject.class.getName());
    }

    @Test
    void otherOtherWorkingTest() throws ClassNotFoundException {
        ClassForNameLib.callClassForName(String.class.getName());
    }

    @Test
    void otherOtherOtherWorkingTest() throws ClassNotFoundException {
        ClassForNameConsuming.callClassForName(TestObject.class.getName());
    }
}