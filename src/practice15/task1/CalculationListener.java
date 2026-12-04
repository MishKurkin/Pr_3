package practice15.task1;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/** Обработчик нажатия на кнопку операции. */
public class CalculationListener implements ActionListener {
    private final CalculatorFrame frame;
    private final Operation operation;

    public CalculationListener(CalculatorFrame frame, Operation operation) {
        this.frame = frame;
        this.operation = operation;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        frame.calculate(operation);
    }
}
