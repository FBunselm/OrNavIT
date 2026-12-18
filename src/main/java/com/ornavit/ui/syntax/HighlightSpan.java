package com.ornavit.ui.syntax;

final class HighlightSpan {
    enum Type {
        KEYWORD,
        COMMENT
    }

    private final int start;
    private final int end;
    private final Type type;

    HighlightSpan(int start, int end, Type type) {
        this.start = start;
        this.end = end;
        this.type = type;
    }

    int getStart() {
        return start;
    }

    int getEnd() {
        return end;
    }

    Type getType() {
        return type;
    }
}
