package practice15.task1;

/** Арифметические операции калькулятора. */
public enum Operation {
    ADD("Сложить"),
    SUBTRACT("Вычесть"),
    MULTIPLY("Умножить"),
    DIVIDE("Разделить");

    private final String title;

    Operation(String title) {
        this.title = title;
    }

    public String getTitle() {
        return title;
    }

    public double apply(double a, double b) {
        switch (this) {
            case ADD:
                return a + b;
            case SUBTRACT:
                return a - b;
            case MULTIPLY:
                return a * b;
            default:
                if (b == 0) {
                    throw new ArithmeticException("Деление на ноль невозможно");
                }
                return a / b;
        }
    }
}
