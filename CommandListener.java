package practice15.task3;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/** Общий обработчик для пунктов меню и кнопок. */
public class CommandListener implements ActionListener {
    private final EditorFrame frame;
    private final MenuCommand command;

    public CommandListener(EditorFrame frame, MenuCommand command) {
        this.frame = frame;
        this.command = command;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        frame.execute(command);
    }
}
