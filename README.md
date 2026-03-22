# Quarkus Config Version Mismatch

Example code to demonstrate the smallrye config and microprofile config mismatch in Quarkus version 3.32.x.
Which causes the build to fail when having a java module.

## Requirements

1. Java Version 25 (other versions should also work fine if the java version in the pom is updated)
2. Maven installed
3. Cloned project with the `quarkusio/quarkus/config-version-mismatch` branch.
   `git clone -b quarkusio/quarkus/config-version-mismatch https://github.com/DerFrZocker/examples.git`

## Test 1

Build the project as is
`mvn clean package`.

The build should fail, because of the version conflict.

## Test 2

Comment out the quarkus dependency management and build the project `mvn clean package`.

The build should succeed because the right microprofile config version is used.

## Test 3

Have the quarkus dependency management present and also the comment out manually specific microprofile config version
and then build the project `mvn clean package`.

The build should succeed because the right microprofile config version is used.
