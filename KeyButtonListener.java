package practice15.task4;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/** Обработчик нажатия на кнопку калькулятора. */
public class KeyButtonListener implements ActionListener {
    private final CalculatorFrame frame;
    private final String key;

    public KeyButtonListener(CalculatorFrame frame, String key) {
        this.frame = frame;
        this.key = key;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        frame.press(key);
    }
}
