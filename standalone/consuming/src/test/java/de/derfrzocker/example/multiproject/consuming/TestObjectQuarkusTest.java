package de.derfrzocker.example.multiproject.consuming;

import de.derfrzocker.example.multiproject.classforname.lib.ClassForNameLib;
import de.derfrzocker.example.multiproject.classforname.lib.LibTestObject;
import io.quarkus.test.junit.QuarkusTest;
import org.junit.jupiter.api.Test;

@QuarkusTest
class TestObjectQuarkusTest {

    @Test
    void notWorkingTest() throws ClassNotFoundException {
        ClassForNameLib.callClassForName(TestObject.class.getName());
    }

    @Test
    void workingTest() throws ClassNotFoundException {
        ClassForNameLib.callClassForName(LibTestObject.class.getName());
    }

    @Test
    void otherWorkingTest() throws ClassNotFoundException {
        ClassForNameLib.callClassForName(String.class.getName());
    }

    @Test
    void otherOtherWorkingTest() throws ClassNotFoundException {
        ClassForNameConsuming.callClassForName(TestObject.class.getName());
    }
}
