package practice15.task3;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.IOException;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.KeyStroke;

/** Окно с меню, двумя кнопками и текстовым полем. */
public class EditorFrame extends JFrame {
    private final JTextArea textArea = new JTextArea("This is the area you can write text", 10, 30);

    public EditorFrame() {
        super("Hello Swing");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setJMenuBar(createMenuBar());

        JPanel buttonPanel = new JPanel(new GridLayout(1, 2, 10, 0));
        buttonPanel.add(createButton(MenuCommand.BUTTON_1));
        buttonPanel.add(createButton(MenuCommand.BUTTON_2));

        JPanel topPanel = new JPanel(new FlowLayout());
        topPanel.add(buttonPanel);

        add(topPanel, BorderLayout.NORTH);
        add(new JScrollPane(textArea), BorderLayout.CENTER);

        pack();
        setLocationRelativeTo(null);
    }

    private JMenuBar createMenuBar() {
        JMenu fileMenu = new JMenu("File");
        fileMenu.add(createItem(MenuCommand.SAVE, KeyEvent.VK_S));
        fileMenu.addSeparator();
        fileMenu.add(createItem(MenuCommand.EXIT, KeyEvent.VK_Q));

        JMenu editMenu = new JMenu("Edit");
        editMenu.add(createItem(MenuCommand.COPY, KeyEvent.VK_C));
        editMenu.add(createItem(MenuCommand.CUT, KeyEvent.VK_X));
        editMenu.add(createItem(MenuCommand.PASTE, KeyEvent.VK_V));

        JMenu helpMenu = new JMenu("Help");
        helpMenu.add(createItem(MenuCommand.ABOUT, KeyEvent.VK_H));

        JMenuBar menuBar = new JMenuBar();
        menuBar.add(fileMenu);
        menuBar.add(editMenu);
        menuBar.add(helpMenu);
        return menuBar;
    }

    private JMenuItem createItem(MenuCommand command, int key) {
        JMenuItem item = new JMenuItem(command.getTitle());
        item.setAccelerator(KeyStroke.getKeyStroke(key, KeyEvent.CTRL_DOWN_MASK));
        item.addActionListener(new CommandListener(this, command));
        return item;
    }

    private JButton createButton(MenuCommand command) {
        JButton button = new JButton(command.getTitle());
        button.addActionListener(new CommandListener(this, command));
        return button;
    }

    /** Выполняет команду, выбранную в меню или нажатием кнопки. */
    public void execute(MenuCommand command) {
        switch (command) {
            case SAVE:
                save();
                break;
            case EXIT:
                dispose();
                System.exit(0);
                break;
            case COPY:
                textArea.copy();
                break;
            case CUT:
                textArea.cut();
                break;
            case PASTE:
                textArea.paste();
                break;
            case ABOUT:
                showMessage("Простой текстовый редактор.\n"
                        + "File - сохранение и выход, Edit - работа с буфером обмена.\n"
                        + "Button 1 - количество символов, Button 2 - очистка поля.");
                break;
            case BUTTON_1:
                showMessage("Символов в тексте: " + textArea.getText().length());
                break;
            case BUTTON_2:
                textArea.setText("");
                textArea.requestFocusInWindow();
                break;
            default:
                break;
        }
    }

    /** Сохраняет текст в файл, выбранный пользователем (в кодировке UTF-8). */
    private void save() {
        JFileChooser chooser = new JFileChooser();
        if (chooser.showSaveDialog(this) != JFileChooser.APPROVE_OPTION) {
            return;
        }
        File file = chooser.getSelectedFile();
        if (file.exists() && JOptionPane.showConfirmDialog(this,
                "Файл уже существует. Заменить?", "Сохранение",
                JOptionPane.YES_NO_OPTION) != JOptionPane.YES_OPTION) {
            return;
        }
        try (Writer writer = Files.newBufferedWriter(file.toPath(), StandardCharsets.UTF_8)) {
            textArea.write(writer);
            showMessage("Файл сохранён: " + file.getAbsolutePath());
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Не удалось сохранить файл: " + e.getMessage(),
                    "Ошибка", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void showMessage(String message) {
        JOptionPane.showMessageDialog(this, message);
    }
}
