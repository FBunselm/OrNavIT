package com.ornavit.ui.syntax;

import java.awt.Color;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import javax.swing.SwingUtilities;
import javax.swing.Timer;
import javax.swing.JTextPane;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.text.BadLocationException;
import javax.swing.text.SimpleAttributeSet;
import javax.swing.text.StyleConstants;
import javax.swing.text.StyledDocument;

public final class SyntaxHighlightController implements AutoCloseable {
    private static final Color KEYWORD_COLOR = new Color(0, 0, 255);
    private static final Color COMMENT_COLOR = new Color(0, 128, 0);
    private static final ExecutorService SCANNER = Executors.newSingleThreadExecutor(task -> {
        Thread thread = new Thread(task, "ornavit-syntax-highlighter");
        thread.setDaemon(true);
        return thread;
    });

    private final StyledDocument document;
    private final SyntaxHighlighter highlighter;
    private final Timer debounceTimer;
    private long revision;
    private Future<?> scanTask;
    private boolean closed;

    public SyntaxHighlightController(JTextPane textPane, LanguageDefinition language) {
        document = textPane.getStyledDocument();
        highlighter = new SyntaxHighlighter(language);
        debounceTimer = new Timer(150, event -> startScan());
        debounceTimer.setRepeats(false);
        document.addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent event) {
                scheduleScan();
            }

            @Override
            public void removeUpdate(DocumentEvent event) {
                scheduleScan();
            }

            @Override
            public void changedUpdate(DocumentEvent event) {
            }
        });
        scheduleScan();
    }

    private void scheduleScan() {
        if (closed) {
            return;
        }
        revision++;
        if (scanTask != null) {
            scanTask.cancel(true);
        }
        debounceTimer.restart();
    }

    private void startScan() {
        if (closed) {
            return;
        }
        final long scanRevision = revision;
        final String text;
        try {
            text = document.getText(0, document.getLength());
        } catch (BadLocationException exception) {
            throw new IllegalStateException("Could not read document for syntax highlighting",
                    exception);
        }
        scanTask = SCANNER.submit(() -> {
            List<HighlightSpan> spans = highlighter.scan(text);
            SwingUtilities.invokeLater(() -> {
                if (!closed && revision == scanRevision) {
                    applyHighlights(spans);
                }
            });
        });
    }

    private void applyHighlights(List<HighlightSpan> spans) {
        SimpleAttributeSet baseAttributes = new SimpleAttributeSet();
        StyleConstants.setForeground(baseAttributes, Color.BLACK);
        document.setCharacterAttributes(0, document.getLength(), baseAttributes, false);

        for (HighlightSpan span : spans) {
            SimpleAttributeSet attributes = new SimpleAttributeSet();
            StyleConstants.setForeground(attributes,
                    span.getType() == HighlightSpan.Type.KEYWORD
                            ? KEYWORD_COLOR : COMMENT_COLOR);
            document.setCharacterAttributes(span.getStart(), span.getEnd() - span.getStart(),
                    attributes, false);
        }
    }

    @Override
    public void close() {
        closed = true;
        revision++;
        debounceTimer.stop();
        if (scanTask != null) {
            scanTask.cancel(true);
        }
    }
}
