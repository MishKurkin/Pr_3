package practice15.task4;

import java.math.BigDecimal;
import java.math.MathContext;

/**
 * Логика калькулятора, не зависящая от интерфейса.
 * Операции выполняются последовательно, в порядке ввода: 2 + 3 * 4 = 20.
 * BigDecimal используется, чтобы 0.1 + 0.2 давало ровно 0.3.
 */
public class CalculatorEngine {
    private static final String ERROR = "Ошибка";

    private String display = "0";
    private BigDecimal accumulator;
    private String operator;
    /** true - следующая цифра начинает новое число. */
    private boolean startNewNumber = true;

    /** true - введён только знак "минус", а цифр числа ещё нет. */
    private boolean onlyMinus;

    public String getDisplay() {
        return display;
    }

    /** Обрабатывает нажатие клавиши: цифры, ".", "+", "-", "*", "/" или "=". */
    public void press(String key) {
        if (display.equals(ERROR)) {
            clear();
        }
        if (key.matches("[0-9]")) {
            onlyMinus = false;
            digit(key);
        } else if (key.equals(".")) {
            onlyMinus = false;
            point();
        } else if (onlyMinus) {
            return; // после знака "минус" ожидается число
        } else if (key.equals("=")) {
            equalsKey();
        } else {
            operatorKey(key);
        }
    }

    public void clear() {
        display = "0";
        accumulator = null;
        operator = null;
        startNewNumber = true;
        onlyMinus = false;
    }

    private void digit(String digit) {
        if (startNewNumber) {
            display = digit;
            startNewNumber = false;
        } else if (display.equals("0")) {
            display = digit;
        } else if (display.equals("-0")) {
            display = "-" + digit;
        } else {
            display += digit;
        }
    }

    private void point() {
        if (startNewNumber) {
            display = "0.";
            startNewNumber = false;
        } else if (!display.contains(".")) {
            display += ".";
        }
    }

    private void operatorKey(String key) {
        // Минус перед числом делает это число отрицательным
        if (key.equals("-") && startNewNumber && (operator != null
                || (accumulator == null && display.equals("0")))) {
            display = "-0";
            startNewNumber = false;
            onlyMinus = true;
            return;
        }
        if (operator != null && !startNewNumber) {
            if (!calculate()) {
                return;
            }
        } else if (operator == null) {
            accumulator = new BigDecimal(display);
        }
        operator = key;
        startNewNumber = true;
    }

    private void equalsKey() {
        if (operator == null || startNewNumber) {
            return;
        }
        if (calculate()) {
            operator = null;
            accumulator = null;
            startNewNumber = true;
        }
    }

    /** Применяет отложенную операцию. Возвращает false при делении на ноль. */
    private boolean calculate() {
        BigDecimal value = new BigDecimal(display);
        switch (operator) {
            case "+":
                accumulator = accumulator.add(value, MathContext.DECIMAL64);
                break;
            case "-":
                accumulator = accumulator.subtract(value, MathContext.DECIMAL64);
                break;
            case "*":
                accumulator = accumulator.multiply(value, MathContext.DECIMAL64);
                break;
            default:
                if (value.signum() == 0) {
                    clear();
                    display = ERROR;
                    return false;
                }
                accumulator = accumulator.divide(value, MathContext.DECIMAL64);
                break;
        }
        display = format(accumulator);
        return true;
    }

    private String format(BigDecimal number) {
        if (number.signum() == 0) {
            return "0";
        }
        return number.stripTrailingZeros().toPlainString();
    }
}
