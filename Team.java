package practice05.task1;

/** Команды, участвующие в матче. */
public enum Team {
    MILAN("AC Milan"),
    MADRID("Real Madrid");

    private final String title;

    Team(String title) {
        this.title = title;
    }

    public String getTitle() {
        return title;
    }
}
