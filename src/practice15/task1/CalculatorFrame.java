package practice15.task1;

import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

/** Окно калькулятора для двух чисел. */
public class CalculatorFrame extends JFrame {
    private final JTextField firstField = new JTextField(10);
    private final JTextField secondField = new JTextField(10);

    public CalculatorFrame() {
        super("Калькулятор");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel inputPanel = new JPanel(new GridLayout(2, 2, 5, 5));
        inputPanel.add(new JLabel("1-е число"));
        inputPanel.add(firstField);
        inputPanel.add(new JLabel("2-е число"));
        inputPanel.add(secondField);

        JPanel buttonPanel = new JPanel(new GridLayout(2, 2, 5, 5));
        for (Operation operation : Operation.values()) {
            JButton button = new JButton(operation.getTitle());
            button.addActionListener(new CalculationListener(this, operation));
            buttonPanel.add(button);
        }

        JPanel content = new JPanel(new GridLayout(2, 1, 5, 10));
        content.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        content.add(inputPanel);
        content.add(buttonPanel);
        add(content);

        pack();
        setLocationRelativeTo(null);
    }

    /** Считывает числа, выполняет операцию и показывает результат во всплывающем окне. */
    public void calculate(Operation operation) {
        try {
            double a = parse(firstField.getText());
            double b = parse(secondField.getText());
            double result = operation.apply(a, b);
            JOptionPane.showMessageDialog(this, "Результат = " + result,
                    "Результат", JOptionPane.INFORMATION_MESSAGE);
        } catch (NumberFormatException e) {
            showError("Ошибка в числах!");
        } catch (ArithmeticException e) {
            showError(e.getMessage());
        }
    }

    /** Принимает в качестве разделителя дробной части и точку, и запятую. */
    private double parse(String text) {
        return Double.parseDouble(text.trim().replace(',', '.'));
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Ошибка", JOptionPane.ERROR_MESSAGE);
    }
}
