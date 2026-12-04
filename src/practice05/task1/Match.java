package practice05.task1;

/** Состояние матча: счёт, последняя забившая команда и победитель. */
public class Match {
    private int milanScore;
    private int madridScore;
    private Team lastScorer;

    public void goal(Team team) {
        if (team == Team.MILAN) {
            milanScore++;
        } else {
            madridScore++;
        }
        lastScorer = team;
    }

    public String getResultText() {
        return "Result: " + milanScore + " X " + madridScore;
    }

    public String getLastScorerText() {
        return "Last Scorer: " + (lastScorer == null ? "N/A" : lastScorer.getTitle());
    }

    public String getWinnerText() {
        if (milanScore == madridScore) {
            return "Winner: DRAW";
        }
        Team winner = milanScore > madridScore ? Team.MILAN : Team.MADRID;
        return "Winner: " + winner.getTitle();
    }
}
