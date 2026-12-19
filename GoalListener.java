package practice05.task1;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/** Обработчик нажатия на кнопку команды. */
public class GoalListener implements ActionListener {
    private final MatchFrame frame;
    private final Team team;

    public GoalListener(MatchFrame frame, Team team) {
        this.frame = frame;
        this.team = team;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        frame.goal(team);
    }
}
