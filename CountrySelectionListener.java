package practice15.task2;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JComboBox;

/** Обработчик выбора пункта в выпадающем списке. */
public class CountrySelectionListener implements ActionListener {
    private final CountryFrame frame;
    private final JComboBox<Country> comboBox;

    public CountrySelectionListener(CountryFrame frame, JComboBox<Country> comboBox) {
        this.frame = frame;
        this.comboBox = comboBox;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Country selected = (Country) comboBox.getSelectedItem();
        if (selected != null) {
            frame.showCountry(selected);
        }
    }
}
