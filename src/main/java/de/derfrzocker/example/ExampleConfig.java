package de.derfrzocker.example;

import io.smallrye.config.ConfigMapping;
import io.smallrye.config.WithDefault;
import io.smallrye.config.WithName;

@ConfigMapping(prefix = "example")
public interface ExampleConfig {

    @WithName("exampleProperty")
    @WithDefault("defaultValue")
    String exampleProperty();
}
