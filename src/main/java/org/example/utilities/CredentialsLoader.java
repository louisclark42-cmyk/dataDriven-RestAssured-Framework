package org.example.utilities;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.example.pojo.Credentials;

import java.io.InputStream;

public class CredentialsLoader {

    private static final Credentials credentials = load();

    private static Credentials load() {
        try {
            ObjectMapper mapper = new ObjectMapper();
            InputStream is = CredentialsLoader.class
                    .getClassLoader()
                    .getResourceAsStream("credentials.json");

            return mapper.readValue(is, Credentials.class);

        } catch (Exception e) {
            throw new RuntimeException("Unable to load credentials.json", e);
        }
    }

    public static Credentials getCredentials() {
        return credentials;
    }
}