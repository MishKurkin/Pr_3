package practice15.task4;

import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.KeyEvent;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.KeyStroke;
import javax.swing.SwingConstants;

/** Окно калькулятора: дисплей, сетка кнопок 4x4 и подпись. Клавиша Esc - сброс. */
public class CalculatorFrame extends JFrame {
    private static final String[] KEYS = {
        "7", "8", "9", "/",
        "4", "5", "6", "*",
        "1", "2", "3", "-",
        "0", ".", "=", "+"
    };

    private final CalculatorEngine engine = new CalculatorEngine();
    private final JTextField display = new JTextField();

    public CalculatorFrame() {
        super("Simple Calculator");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        display.setEditable(false);
        display.setHorizontalAlignment(JTextField.RIGHT);
        display.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 24));
        display.setText(engine.getDisplay());

        JPanel keyPanel = new JPanel(new GridLayout(4, 4, 8, 8));
        for (String key : KEYS) {
            JButton button = new JButton(key);
            button.addActionListener(new KeyButtonListener(this, key));
            keyPanel.add(button);
        }

        JPanel content = new JPanel(new BorderLayout(0, 10));
        content.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        content.add(display, BorderLayout.NORTH);
        content.add(keyPanel, BorderLayout.CENTER);
        content.add(new JLabel("Simple Calculator", SwingConstants.CENTER), BorderLayout.SOUTH);
        setContentPane(content);

        content.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW)
                .put(KeyStroke.getKeyStroke(KeyEvent.VK_ESCAPE, 0), "clear");
        content.getActionMap().put("clear", new ClearAction(this));

        setSize(320, 320);
        setLocationRelativeTo(null);
    }

    public void press(String key) {
        engine.press(key);
        display.setText(engine.getDisplay());
    }

    public void clear() {
        engine.clear();
        display.setText(engine.getDisplay());
    }
}
