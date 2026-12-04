package practice05.task1;

import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.SwingConstants;

/** Окно с таблицей результатов матча. */
public class MatchFrame extends JFrame {
    private final Match match = new Match();
    private final JLabel resultLabel = new JLabel("", SwingConstants.CENTER);
    private final JLabel lastScorerLabel = new JLabel("", SwingConstants.CENTER);
    private final JLabel winnerLabel = new JLabel("", SwingConstants.CENTER);

    public MatchFrame() {
        super("Milan - Madrid");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(5, 1, 5, 5));

        JButton milanButton = new JButton(Team.MILAN.getTitle());
        JButton madridButton = new JButton(Team.MADRID.getTitle());
        milanButton.addActionListener(new GoalListener(this, Team.MILAN));
        madridButton.addActionListener(new GoalListener(this, Team.MADRID));

        add(milanButton);
        add(madridButton);
        add(resultLabel);
        add(lastScorerLabel);
        add(winnerLabel);

        refresh();
        setSize(350, 250);
        setLocationRelativeTo(null);
    }

    /** Засчитывает гол команде и обновляет надписи. */
    public void goal(Team team) {
        match.goal(team);
        refresh();
    }

    private void refresh() {
        resultLabel.setText(match.getResultText());
        lastScorerLabel.setText(match.getLastScorerText());
        winnerLabel.setText(match.getWinnerText());
    }
}
