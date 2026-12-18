package com.ornavit.ui.syntax;

import java.util.Collections;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;

public final class LanguageDefinition {
    private final Set<String> keywords;
    private final boolean caseSensitive;
    private final String lineComment;
    private final String blockCommentStart;
    private final String blockCommentEnd;
    private final Set<Character> stringDelimiters;

    LanguageDefinition(Set<String> keywords, boolean caseSensitive, String lineComment,
                       String blockCommentStart, String blockCommentEnd,
                       Set<Character> stringDelimiters) {
        Set<String> normalizedKeywords = new HashSet<String>();
        for (String keyword : keywords) {
            normalizedKeywords.add(caseSensitive ? keyword : keyword.toLowerCase(Locale.ROOT));
        }
        this.keywords = Collections.unmodifiableSet(normalizedKeywords);
        this.caseSensitive = caseSensitive;
        this.lineComment = lineComment;
        this.blockCommentStart = blockCommentStart;
        this.blockCommentEnd = blockCommentEnd;
        this.stringDelimiters = Collections.unmodifiableSet(
                new HashSet<Character>(stringDelimiters));
    }

    boolean isKeyword(String word) {
        return keywords.contains(caseSensitive ? word : word.toLowerCase(Locale.ROOT));
    }

    String getLineComment() {
        return lineComment;
    }

    String getBlockCommentStart() {
        return blockCommentStart;
    }

    String getBlockCommentEnd() {
        return blockCommentEnd;
    }

    boolean isStringDelimiter(char character) {
        return stringDelimiters.contains(character);
    }
}
