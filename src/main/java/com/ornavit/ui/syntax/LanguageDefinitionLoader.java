package com.ornavit.ui.syntax;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.HashSet;
import java.util.Properties;
import java.util.Set;

public final class LanguageDefinitionLoader {
    private LanguageDefinitionLoader() {
    }

    public static LanguageDefinition load(String languageName) {
        String resourcePath = "/syntax/" + languageName + ".properties";
        InputStream resource = LanguageDefinitionLoader.class.getResourceAsStream(resourcePath);
        if (resource == null) {
            throw new IllegalArgumentException("No syntax definition found: " + resourcePath);
        }

        Properties properties = new Properties();
        try (InputStream input = resource;
             InputStreamReader reader = new InputStreamReader(input, StandardCharsets.UTF_8)) {
            properties.load(reader);
        } catch (IOException exception) {
            throw new IllegalStateException("Could not load syntax definition: " + resourcePath,
                    exception);
        }

        Set<String> keywords = parseWords(required(properties, "keywords"));
        if (keywords.isEmpty()) {
            throw new IllegalArgumentException("Syntax definition has no keywords: " + resourcePath);
        }
        boolean caseSensitive = Boolean.parseBoolean(properties.getProperty(
                "caseSensitive", "true"));
        String lineComment = properties.getProperty("lineComment", "").trim();
        String blockCommentStart = properties.getProperty("blockCommentStart", "").trim();
        String blockCommentEnd = properties.getProperty("blockCommentEnd", "").trim();
        if (blockCommentStart.isEmpty() != blockCommentEnd.isEmpty()) {
            throw new IllegalArgumentException(
                    "Block comment start and end must both be configured: " + resourcePath);
        }

        Set<Character> stringDelimiters = parseDelimiters(
                properties.getProperty("stringDelimiters", ""));
        return new LanguageDefinition(keywords, caseSensitive, lineComment,
                blockCommentStart, blockCommentEnd, stringDelimiters);
    }

    private static String required(Properties properties, String name) {
        String value = properties.getProperty(name);
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException("Missing property: " + name);
        }
        return value;
    }

    private static Set<String> parseWords(String value) {
        Set<String> words = new HashSet<String>();
        for (String word : value.split("[,\\s]+")) {
            if (!word.isEmpty()) {
                words.add(word);
            }
        }
        return words;
    }

    private static Set<Character> parseDelimiters(String value) {
        Set<Character> delimiters = new HashSet<Character>();
        for (char character : value.toCharArray()) {
            if (!Character.isWhitespace(character) && character != ',') {
                delimiters.add(character);
            }
        }
        return delimiters;
    }
}
