# QuarkusTest and Class#forName

Example code to demonstrate that QuarkusTest does not allow Class#forName to be used by other libs for Objects in the
project.

## Requirements

1. Java Version 25 (other versions should also work fine if the java version in the pom is updated)
2. Maven installed
3. Cloned project with the `quarkusio/quarkus/quarkustest-and-class-for-name` branch.
   `git clone -b quarkusio/quarkus/quarkustest-and-class-for-name https://github.com/DerFrZocker/examples.git`

## Test 1

The first test is in the directory `hamcrest-pojo` and uses the Hamcrest pojo library from spotify.
Hamcrest pojo uses `Class#forName` to load / get class it tests, which, if it is an object in the project, will fail.

Build the project

```shell
cd hamcrest-pojo
mvn clean package
```

The build should fail, because of the `TestObjectQuarkusTest#notWorkingTest`, which throws a `ClassNotFoundException`
complaining, that Hamecrest pojo cannot find the class `TestObject`.
This error only happens if QuarkusTest is used, normal unit tests will work fine (see `TestObjectNormalTest`).

## Test 2

The second test uses a multi-project maven project, where the class for name call is in another subproject than the
test.

```shell
cd multi-project
mvn clean package
```

The build should succeed, because will the `Class#forName` is not in the same subproject, it is still in the same maven
project.

## Test 3

The third test uses two standalone maven projects, where the `Class#forName` call is in another project than the test.

First build the project, which contains the library for the class for name call.

```shell
cd standalone/class-for-name-lib
mvn clean install
```

Second build the project.

```shell
cd standalone/consuming
mvn clean project
```

The consuming project should fail, to build, with a `ClassForNameException`, similar to the first test.
