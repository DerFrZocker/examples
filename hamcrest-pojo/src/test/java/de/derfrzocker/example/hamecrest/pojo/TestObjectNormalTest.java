package de.derfrzocker.example.hamecrest.pojo;

import static com.spotify.hamcrest.pojo.IsPojo.pojo;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;
import org.junit.jupiter.api.Test;

class TestObjectNormalTest {

    @Test
    void workingTest() {

        TestObject testObject = new TestObject("test");

        assertThat(testObject, pojo(TestObject.class).where(TestObject::name, equalTo("test")));
    }

    @Test
    void otherWorkingTest() {

        String test = "test";

        assertThat(test, pojo(String.class).where(String::length, equalTo(4)));
    }
}
