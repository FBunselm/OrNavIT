package com.ornavit.ui.syntax;

import java.util.ArrayList;
import java.util.List;

final class SyntaxHighlighter {
    private final LanguageDefinition language;

    SyntaxHighlighter(LanguageDefinition language) {
        this.language = language;
    }

    List<HighlightSpan> scan(String text) {
        List<HighlightSpan> spans = new ArrayList<HighlightSpan>();
        int index = 0;
        while (index < text.length() && !Thread.currentThread().isInterrupted()) {
            if (startsWith(text, index, language.getLineComment())) {
                int start = index;
                while (index < text.length() && text.charAt(index) != '\n'
                        && text.charAt(index) != '\r') {
                    index++;
                }
                spans.add(new HighlightSpan(start, index, HighlightSpan.Type.COMMENT));
            } else if (startsWith(text, index, language.getBlockCommentStart())) {
                int start = index;
                int end = text.indexOf(language.getBlockCommentEnd(),
                        index + language.getBlockCommentStart().length());
                index = end < 0 ? text.length() : end + language.getBlockCommentEnd().length();
                spans.add(new HighlightSpan(start, index, HighlightSpan.Type.COMMENT));
            } else if (language.isStringDelimiter(text.charAt(index))) {
                index = skipString(text, index);
            } else if (isWordStart(text.charAt(index))) {
                int start = index++;
                while (index < text.length() && isWordPart(text.charAt(index))) {
                    index++;
                }
                if (language.isKeyword(text.substring(start, index))) {
                    spans.add(new HighlightSpan(start, index, HighlightSpan.Type.KEYWORD));
                }
            } else {
                index++;
            }
        }
        return spans;
    }

    private int skipString(String text, int start) {
        char delimiter = text.charAt(start);
        int index = start + 1;
        while (index < text.length() && !Thread.currentThread().isInterrupted()) {
            char character = text.charAt(index++);
            if (character == delimiter) {
                if (index < text.length() && text.charAt(index) == delimiter) {
                    index++;
                } else {
                    break;
                }
            } else if (character == '\\' && index < text.length()) {
                index++;
            }
        }
        return index;
    }

    private boolean startsWith(String text, int index, String token) {
        return !token.isEmpty() && text.startsWith(token, index);
    }

    private boolean isWordStart(char character) {
        return Character.isLetter(character) || character == '_';
    }

    private boolean isWordPart(char character) {
        return Character.isLetterOrDigit(character) || character == '_' || character == '$';
    }
}
