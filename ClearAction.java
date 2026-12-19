package practice15.task4;

import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;

/** Сброс калькулятора по клавише Esc. */
public class ClearAction extends AbstractAction {
    private final CalculatorFrame frame;

    public ClearAction(CalculatorFrame frame) {
        this.frame = frame;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        frame.clear();
    }
}
