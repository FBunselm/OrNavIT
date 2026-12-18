package com.ornavit.ui;

import com.ornavit.app.ApplicationContext;
import com.ornavit.ui.component.ResultTable;
import com.ornavit.ui.component.SqlEditorTab;
import com.ornavit.ui.component.StatusBar;
import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Insets;
import java.awt.event.InputEvent;
import java.awt.event.KeyEvent;
import java.beans.PropertyVetoException;
import java.util.IdentityHashMap;
import java.util.Map;
import java.util.ResourceBundle;
import javax.swing.AbstractAction;
import javax.swing.Action;
import javax.swing.ButtonGroup;
import javax.swing.DefaultDesktopManager;
import javax.swing.Icon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.JDesktopPane;
import javax.swing.JInternalFrame;
import javax.swing.JSplitPane;
import javax.swing.JToggleButton;
import javax.swing.JToolBar;
import javax.swing.JTabbedPane;
import javax.swing.JTextPane;
import javax.swing.KeyStroke;
import javax.swing.UIManager;
import javax.swing.event.InternalFrameAdapter;
import javax.swing.event.InternalFrameEvent;

public final class MainFrame extends JFrame {
    private static final Font MENU_FONT = new Font("Arial", Font.PLAIN, 18);

    private final JDesktopPane desktopPane = new JDesktopPane();
    private final JToolBar windowTaskbar = new JToolBar();
    private final ButtonGroup windowButtonGroup = new ButtonGroup();
    private final Map<JInternalFrame, JToggleButton> windowButtons =
            new IdentityHashMap<JInternalFrame, JToggleButton>();
    private final Map<JInternalFrame, JTabbedPane> editorWindows =
            new IdentityHashMap<JInternalFrame, JTabbedPane>();
    private final ResourceBundle messages;
    private final StatusBar statusBar = new StatusBar();
    private int newDocumentNumber;
    private int newWindowNumber;

    public MainFrame(ApplicationContext applicationContext) {
        super(ResourceBundle.getBundle("com.ornavit.ui.messages").getString("application.title"));
        messages = ResourceBundle.getBundle("com.ornavit.ui.messages");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(960, 640));
        setLayout(new BorderLayout());

        desktopPane.setDesktopManager(new DefaultDesktopManager());
        windowTaskbar.setFloatable(false);
        windowTaskbar.setFont(MENU_FONT);

        setJMenuBar(createMenuBar());
        add(createToolbars(), BorderLayout.NORTH);
        add(createWorkspace(), BorderLayout.CENTER);
        add(statusBar, BorderLayout.SOUTH);
        newDocument();
        setLocationByPlatform(true);
    }

    private JMenuBar createMenuBar() {
        JMenuBar menuBar = new JMenuBar();
        menuBar.setFont(MENU_FONT);

        JMenu fileMenu = new JMenu(messages.getString("menu.file"));
        fileMenu.setFont(MENU_FONT);

        JMenuItem newItem = createMenuItem(messages.getString("menu.new"), MENU_FONT);
        newItem.addActionListener(event -> newDocument());
        fileMenu.add(newItem);

        JMenuItem newWindowItem = createMenuItem(messages.getString("menu.newWindow"), MENU_FONT);
        newWindowItem.addActionListener(event -> newWindow());
        fileMenu.add(newWindowItem);

        JMenuItem exitItem = createMenuItem(messages.getString("menu.exit"), MENU_FONT);
        exitItem.addActionListener(event -> System.exit(0));
        fileMenu.add(exitItem);
        menuBar.add(fileMenu);

        JMenu editMenu = new JMenu(messages.getString("menu.edit"));
        editMenu.setFont(MENU_FONT);
        editMenu.add(createEditMenuItem(
                messages.getString("menu.copy"), KeyEvent.VK_C, this::copyCurrentText));
        editMenu.add(createEditMenuItem(
                messages.getString("menu.cut"), KeyEvent.VK_X, this::cutCurrentText));
        editMenu.add(createEditMenuItem(
                messages.getString("menu.paste"), KeyEvent.VK_V, this::pasteIntoCurrentText));
        menuBar.add(editMenu);
        return menuBar;
    }

    private static JMenuItem createMenuItem(String text, Font font) {
        JMenuItem menuItem = new JMenuItem(text);
        menuItem.setFont(font);
        return menuItem;
    }

    private JMenuItem createEditMenuItem(String text, int keyCode, Runnable action) {
        JMenuItem menuItem = createMenuItem(text, MENU_FONT);
        menuItem.setAccelerator(KeyStroke.getKeyStroke(keyCode, InputEvent.CTRL_DOWN_MASK));
        menuItem.addActionListener(event -> action.run());
        return menuItem;
    }

    private JPanel createToolbars() {
        JPanel toolbars = new JPanel(new BorderLayout());
        toolbars.add(createMainToolBar(), BorderLayout.NORTH);
        toolbars.add(windowTaskbar, BorderLayout.SOUTH);
        return toolbars;
    }

    private JToolBar createMainToolBar() {
        JToolBar toolBar = new JToolBar();
        toolBar.setFloatable(false);

        Action newAction = new AbstractAction() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent event) {
                newWindow();
            }
        };
        Icon newIcon = UIManager.getIcon("FileView.fileIcon");
        if (newIcon != null) {
            newAction.putValue(Action.SMALL_ICON, newIcon);
        }
        newAction.putValue(Action.SHORT_DESCRIPTION, messages.getString("toolbar.new"));

        JButton newButton = new JButton(newAction);
        newButton.setToolTipText(messages.getString("toolbar.new"));
        toolBar.add(newButton);
        return toolBar;
    }

    private JSplitPane createWorkspace() {
        ResultTable resultTable = new ResultTable();
        JSplitPane editorWorkspace =
                new JSplitPane(JSplitPane.VERTICAL_SPLIT, desktopPane, resultTable);
        editorWorkspace.setDividerLocation(360);
        editorWorkspace.setResizeWeight(0.65);

        JPanel emptyLeftPanel = new JPanel();
        JSplitPane workspace =
                new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, emptyLeftPanel, editorWorkspace);
        workspace.setResizeWeight(0.25);
        workspace.setDividerLocation(0.25);
        return workspace;
    }

    private void newDocument() {
        JTabbedPane tabs = getCurrentEditorTabs();
        if (tabs == null) {
            newWindow();
            return;
        }
        addEditorTab(tabs);
    }

    private void newWindow() {
        newWindowNumber++;
        String title = messages.getString("window.editor.title") + newWindowNumber;
        JTabbedPane tabs = new JTabbedPane();
        tabs.setFont(MENU_FONT);
        JInternalFrame editorWindow = new JInternalFrame(title, true, true, true, true);
        editorWindow.setDefaultCloseOperation(JInternalFrame.DISPOSE_ON_CLOSE);
        editorWindow.setContentPane(tabs);
        editorWindows.put(editorWindow, tabs);
        editorWindow.setSize(560, 360);

        int offset = ((newWindowNumber - 1) % 12) * 24;
        editorWindow.setLocation(20 + offset, 20 + offset);
        editorWindow.addInternalFrameListener(new InternalFrameAdapter() {
            @Override
            public void internalFrameActivated(InternalFrameEvent event) {
                updateTaskbarSelection(editorWindow);
            }

            @Override
            public void internalFrameIconified(InternalFrameEvent event) {
                updateTaskbarSelection(desktopPane.getSelectedFrame());
            }

            @Override
            public void internalFrameDeiconified(InternalFrameEvent event) {
                updateTaskbarSelection(editorWindow);
            }

            @Override
            public void internalFrameClosed(InternalFrameEvent event) {
                JTabbedPane closedTabs = editorWindows.remove(editorWindow);
                if (closedTabs != null) {
                    disposeEditorTabs(closedTabs);
                }
                removeWindowButton(editorWindow);
                updateTaskbarSelection(desktopPane.getSelectedFrame());
            }
        });

        desktopPane.add(editorWindow);
        addWindowButton(editorWindow, title);
        editorWindow.setVisible(true);
        selectWindow(editorWindow);
        addEditorTab(tabs);
    }

    private void addEditorTab(JTabbedPane tabs) {
        newDocumentNumber++;
        String title = messages.getString("tab.new.title") + " " + newDocumentNumber;
        SqlEditorTab editor = new SqlEditorTab("");
        tabs.addTab(title, editor);
        int tabIndex = tabs.indexOfComponent(editor);
        tabs.setTabComponentAt(tabIndex, createTabHeader(title, tabs, editor));
        tabs.setSelectedIndex(tabIndex);
    }

    private JPanel createTabHeader(String title, JTabbedPane tabs, SqlEditorTab editor) {
        JPanel tabHeader = new JPanel(new FlowLayout(FlowLayout.LEFT, 4, 0));
        tabHeader.setOpaque(false);

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(tabs.getFont());
        tabHeader.add(titleLabel);

        JButton closeButton = new JButton("x");
        closeButton.setFont(new Font("Arial", Font.PLAIN, 12));
        closeButton.setMargin(new Insets(0, 0, 0, 0));
        closeButton.setBorderPainted(false);
        closeButton.setContentAreaFilled(false);
        closeButton.setFocusable(false);
        closeButton.setToolTipText(messages.getString("tab.close.tooltip"));
        closeButton.addActionListener(event -> closeTab(tabs, editor));
        tabHeader.add(closeButton);

        return tabHeader;
    }

    private void closeTab(JTabbedPane tabs, SqlEditorTab editor) {
        int tabIndex = tabs.indexOfComponent(editor);
        if (tabIndex < 0) {
            return;
        }
        editor.dispose();
        tabs.removeTabAt(tabIndex);
    }

    private void disposeEditorTabs(JTabbedPane tabs) {
        for (int index = 0; index < tabs.getTabCount(); index++) {
            Object component = tabs.getComponentAt(index);
            if (component instanceof SqlEditorTab) {
                ((SqlEditorTab) component).dispose();
            }
        }
    }

    private void addWindowButton(JInternalFrame editorWindow, String title) {
        JToggleButton windowButton = new JToggleButton(title);
        windowButton.setFont(MENU_FONT);
        windowButton.addActionListener(event -> selectWindow(editorWindow));
        windowButtons.put(editorWindow, windowButton);
        windowButtonGroup.add(windowButton);
        windowTaskbar.add(windowButton);
        windowTaskbar.revalidate();
        windowTaskbar.repaint();
    }

    private void removeWindowButton(JInternalFrame editorWindow) {
        JToggleButton windowButton = windowButtons.remove(editorWindow);
        if (windowButton != null) {
            windowButtonGroup.remove(windowButton);
            windowTaskbar.remove(windowButton);
            windowTaskbar.revalidate();
            windowTaskbar.repaint();
        }
    }

    private void selectWindow(JInternalFrame editorWindow) {
        if (editorWindow == null || !editorWindow.isDisplayable()) {
            return;
        }
        try {
            if (editorWindow.isIcon()) {
                editorWindow.setIcon(false);
            }
            editorWindow.setSelected(true);
            editorWindow.toFront();
            updateTaskbarSelection(editorWindow);
        } catch (PropertyVetoException exception) {
            statusBar.showMessage(messages.getString("window.activate.error"));
        }
    }

    private void updateTaskbarSelection(JInternalFrame editorWindow) {
        JToggleButton windowButton = windowButtons.get(editorWindow);
        if (windowButton != null) {
            windowButton.setSelected(true);
        } else {
            windowButtonGroup.clearSelection();
        }
    }

    private JTextPane getCurrentTextPane() {
        JInternalFrame selectedWindow = desktopPane.getSelectedFrame();
        JTabbedPane tabs = editorWindows.get(selectedWindow);
        if (tabs != null) {
            Component selectedTab = tabs.getSelectedComponent();
            if (selectedTab instanceof SqlEditorTab) {
                return ((SqlEditorTab) selectedTab).getTextPane();
            }
        }
        return null;
    }

    private JTabbedPane getCurrentEditorTabs() {
        return editorWindows.get(desktopPane.getSelectedFrame());
    }

    private void copyCurrentText() {
        JTextPane textPane = getCurrentTextPane();
        if (textPane != null) {
            textPane.copy();
        }
    }

    private void cutCurrentText() {
        JTextPane textPane = getCurrentTextPane();
        if (textPane != null) {
            textPane.cut();
        }
    }

    private void pasteIntoCurrentText() {
        JTextPane textPane = getCurrentTextPane();
        if (textPane != null) {
            textPane.paste();
        }
    }
}
