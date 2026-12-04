package practice15.task3;

/** Команды меню и кнопок. */
public enum MenuCommand {
    SAVE("Save"),
    EXIT("Exit"),
    COPY("Copy"),
    CUT("Cut"),
    PASTE("Paste"),
    ABOUT("About"),
    BUTTON_1("Button 1"),
    BUTTON_2("Button 2");

    private final String title;

    MenuCommand(String title) {
        this.title = title;
    }

    public String getTitle() {
        return title;
    }
}
