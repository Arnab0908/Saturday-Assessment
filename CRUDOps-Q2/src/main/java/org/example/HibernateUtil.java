package org.example;

import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

public class HibernateUtil {

    private static EntityManagerFactory emf;

    public static EntityManagerFactory getEntityManagerFactory() {
        if (emf == null) {
            emf = buildEntityManagerFactory();
        }
        return emf;
    }

    private static EntityManagerFactory buildEntityManagerFactory() {
        Properties props = new Properties();

        // Load db.properties from classpath
        try (InputStream input = HibernateUtil.class
                .getClassLoader()
                .getResourceAsStream("db.properties")) {

            if (input == null) {
                throw new RuntimeException("db.properties not found in classpath. " +
                        "Copy db.properties.example to db.properties and fill in your values.");
            }
            props.load(input);

        } catch (IOException e) {
            throw new RuntimeException("Failed to load db.properties", e);
        }

        // Override persistence.xml properties at runtime
        Map<String, String> overrides = new HashMap<>();
        overrides.put("jakarta.persistence.jdbc.driver",   props.getProperty("db.driver"));
        overrides.put("jakarta.persistence.jdbc.url",      props.getProperty("db.url"));
        overrides.put("jakarta.persistence.jdbc.user",     props.getProperty("db.user"));
        overrides.put("jakarta.persistence.jdbc.password", props.getProperty("db.password"));
        overrides.put("hibernate.dialect",                 props.getProperty("db.dialect"));

        return Persistence.createEntityManagerFactory("customerPU", overrides);
    }

    public static void shutdown() {
        if (emf != null) emf.close();
    }
}
