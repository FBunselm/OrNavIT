package com.ornavit.ui.component;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Rectangle;
import java.beans.PropertyChangeListener;
import javax.swing.JComponent;
import javax.swing.JTextPane;
import javax.swing.JViewport;
import javax.swing.Scrollable;
import javax.swing.SwingConstants;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.text.Element;

final class LineNumberView extends JComponent implements Scrollable {
    private static final int HORIZONTAL_PADDING = 8;

    private final JTextPane textPane;
    private final DocumentListener documentListener = new DocumentListener() {
        @Override
        public void insertUpdate(DocumentEvent event) {
            updateView();
        }

        @Override
        public void removeUpdate(DocumentEvent event) {
            updateView();
        }

        @Override
        public void changedUpdate(DocumentEvent event) {
            updateView();
        }
    };
    private final PropertyChangeListener fontListener = event -> updateView();

    LineNumberView(JTextPane textPane) {
        this.textPane = textPane;
        setOpaque(true);
        setBackground(Color.LIGHT_GRAY);
        setForeground(Color.DARK_GRAY);
        setFont(textPane.getFont());

        textPane.getDocument().addDocumentListener(documentListener);
        textPane.addPropertyChangeListener("font", fontListener);
        updateView();
    }

    @Override
    public Dimension getPreferredSize() {
        FontMetrics metrics = getFontMetrics(textPane.getFont());
        int lineCount = getLineCount();
        int width = metrics.stringWidth("00000") + HORIZONTAL_PADDING * 2;
        int height = lineCount * metrics.getHeight()
                + textPane.getInsets().top + textPane.getInsets().bottom;
        return new Dimension(width, height);
    }

    @Override
    protected void paintComponent(Graphics graphics) {
        super.paintComponent(graphics);

        FontMetrics metrics = graphics.getFontMetrics(textPane.getFont());
        int lineHeight = metrics.getHeight();
        int topInset = textPane.getInsets().top;
        Rectangle clip = graphics.getClipBounds();
        graphics.setColor(getBackground());
        graphics.fillRect(0, 0, getWidth(), getHeight());

        int firstLine = Math.max(0, (clip.y - topInset) / lineHeight);
        int lastLine = Math.min(getLineCount() - 1,
                (clip.y + clip.height - topInset) / lineHeight);

        graphics.setFont(textPane.getFont());
        graphics.setColor(getForeground());
        for (int line = firstLine; line <= lastLine; line++) {
            String lineNumber = Integer.toString(line + 1);
            int x = getWidth() - HORIZONTAL_PADDING - metrics.stringWidth(lineNumber);
            int y = topInset + line * lineHeight + metrics.getAscent();
            graphics.drawString(lineNumber, x, y);
        }
    }

    @Override
    public Dimension getPreferredScrollableViewportSize() {
        return getPreferredSize();
    }

    @Override
    public int getScrollableUnitIncrement(Rectangle visibleRect, int orientation, int direction) {
        return orientation == SwingConstants.VERTICAL
                ? getFontMetrics(textPane.getFont()).getHeight()
                : HORIZONTAL_PADDING;
    }

    @Override
    public int getScrollableBlockIncrement(Rectangle visibleRect, int orientation, int direction) {
        return orientation == SwingConstants.VERTICAL
                ? Math.max(1, visibleRect.height - getFontMetrics(textPane.getFont()).getHeight())
                : Math.max(1, visibleRect.width - HORIZONTAL_PADDING);
    }

    @Override
    public boolean getScrollableTracksViewportWidth() {
        return true;
    }

    @Override
    public boolean getScrollableTracksViewportHeight() {
        if (!(getParent() instanceof JViewport)) {
            return false;
        }
        return ((JViewport) getParent()).getExtentSize().height > getPreferredSize().height;
    }

    private int getLineCount() {
        Element root = textPane.getDocument().getDefaultRootElement();
        return Math.max(1, root.getElementCount());
    }

    private void updateView() {
        setFont(textPane.getFont());
        revalidate();
        repaint();
    }
}
