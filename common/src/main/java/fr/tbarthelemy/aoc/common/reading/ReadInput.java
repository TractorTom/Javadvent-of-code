package fr.tbarthelemy.aoc.common.reading;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

public class ReadInput {

    private static String[] read(String path) {
        try (InputStream input = ReadInput.class
                .getClassLoader()
                .getResourceAsStream(path)) {

            if (input == null) {
                throw new IllegalArgumentException(
                        "Fichier introuvable dans le classpath : " + path
                );
            }

            return new String(
                    input.readAllBytes(),
                    StandardCharsets.UTF_8
            ).split("\\R");

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static String[] read(int day) {
        return read(day, false);
    }

    public static String[] read(int day, boolean test) {
        String path = (test ? "examples" : "inputs")
                + "/day" + day + ".txt";

        return read(path);
    }
}
