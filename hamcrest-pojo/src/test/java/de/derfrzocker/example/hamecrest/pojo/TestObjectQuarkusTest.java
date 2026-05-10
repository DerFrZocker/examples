package de.derfrzocker.example.hamecrest.pojo;

import static com.spotify.hamcrest.pojo.IsPojo.pojo;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;
import io.quarkus.test.junit.QuarkusTest;
import org.junit.jupiter.api.Test;

@QuarkusTest
class TestObjectQuarkusTest {

    @Test
    void notWorkingTest() {

        // Object from this project
        TestObject testObject = new TestObject("test");

        assertThat(testObject, pojo(TestObject.class).where(TestObject::name, equalTo("test")));
    }

    @Test
    void workingTest() {

        // Object not from this project
        String test = "test";

        assertThat(test, pojo(String.class).where(String::length, equalTo(4)));
    }
}
