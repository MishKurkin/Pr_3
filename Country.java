package practice15.task2;

/** Информация о стране. */
public class Country {
    private final String name;
    private final String capital;
    private final String location;
    private final String language;
    private final String currency;

    public Country(String name, String capital, String location,
                   String language, String currency) {
        this.name = name;
        this.capital = capital;
        this.location = location;
        this.language = language;
        this.currency = currency;
    }

    public String getInfo() {
        return "Страна: " + name + "\n"
                + "Столица: " + capital + "\n"
                + "Расположение: " + location + "\n"
                + "Основной язык: " + language + "\n"
                + "Валюта: " + currency;
    }

    /** Этот текст отображается в выпадающем списке. */
    @Override
    public String toString() {
        return name;
    }
}
