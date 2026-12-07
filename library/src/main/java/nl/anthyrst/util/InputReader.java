package nl.anthyrst.util;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

public class InputReader {

    private InputReader() {
        // utility class has no public constructor
    }

    @SuppressWarnings("DataFlowIssue")
    public static String read(Class<?> clazz, String file) {
        try (InputStream is = clazz.getClassLoader().getResourceAsStream(file);
             BufferedReader reader = new BufferedReader(new InputStreamReader(is))) {
            return reader.readAllAsString();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
