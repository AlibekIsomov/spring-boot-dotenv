package com.dotenv;

import org.junit.jupiter.api.Test;

import org.springframework.core.env.PropertySource;
import org.springframework.core.io.ClassPathResource;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class DotenvPropertySourceLoaderTest {

    @Test
    void testEnvFileLoadsCorrectly() throws Exception {
        DotEnvPropertySourceLoader loader = new DotEnvPropertySourceLoader();
        List<PropertySource<?>> sources = loader.load("test-env", new ClassPathResource(".env"));

        assertNotNull(sources);
        assertFalse(sources.isEmpty());

        PropertySource<?> source = sources.get(0);
        assertEquals("env", source.getProperty("DB_USER"));
        assertEquals("envTesting!", source.getProperty("DB_PASS"));
    }
}
