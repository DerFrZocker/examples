# QuarkusTests, Tags and Testcontainers

## Requirements

1. Java Version 25 (other versions should also work fine if the java version in the pom is updated)
2. Maven installed
3. Cloned project with the `quarkusio/quarkus/tags-and-testcontainers` branch.
   `git clone -b quarkusio/quarkus/tags-and-testcontainers https://github.com/DerFrZocker/examples.git`

## Test 1

Build the project with `mvn clean package`.

See that, because QuarkusTest are disabled in the pom via `excludedGroups`, no tests are run and Quarkus won't start.
But because postgres is defined as a dependency, the testcontainers still start.
