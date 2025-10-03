package com.ali.dotenv;

import org.springframework.boot.env.PropertySourceLoader;
import org.springframework.core.env.PropertiesPropertySource;
import org.springframework.core.env.PropertySource;
import org.springframework.core.io.Resource;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.List;
import java.util.Properties;

public class DotEnvPropertySourceLoader implements PropertySourceLoader {

    @Override
    public String[] getFileExtensions() {
        return new String[]{"env"};
    }

    @Override
    public List<PropertySource<?>> load(String name, Resource resource) throws IOException {
        Properties properties = new Properties();
        try(BufferedReader reader = new BufferedReader(new InputStreamReader(resource.getInputStream()))) {
            reader.lines().filter(line -> line.contains("=") && !line.contains("#"))
                    .forEach(
                            line -> {
                                String[] parts = line.split("=");
                                properties.put(parts[0].trim(), parts[1].trim());
                            }
                    );
        }
        return List.of(new PropertiesPropertySource(name, properties));
    }
}
