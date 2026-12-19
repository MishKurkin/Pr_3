package practice15.task2;

/** Список стран для меню выбора. */
public class CountryRepository {
    public static Country[] getAll() {
        return new Country[]{
            new Country("Australia", "Канберра", "Австралия и Океания",
                    "английский", "австралийский доллар"),
            new Country("China", "Пекин", "Восточная Азия",
                    "китайский", "юань"),
            new Country("England", "Лондон", "остров Великобритания (часть Соединённого Королевства)",
                    "английский", "фунт стерлингов"),
            new Country("Russia", "Москва", "Восточная Европа и Северная Азия",
                    "русский", "российский рубль")
        };
    }
}
