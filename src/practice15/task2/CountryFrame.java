package practice15.task2;

import java.awt.BorderLayout;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

/** Окно с выпадающим списком стран и областью с информацией. */
public class CountryFrame extends JFrame {
    private final JTextArea infoArea = new JTextArea(7, 45);

    public CountryFrame() {
        super("Hello Swing");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(5, 5));

        JComboBox<Country> comboBox = new JComboBox<>(CountryRepository.getAll());
        comboBox.addActionListener(new CountrySelectionListener(this, comboBox));

        infoArea.setEditable(false);
        infoArea.setLineWrap(true);
        infoArea.setWrapStyleWord(true);

        add(comboBox, BorderLayout.NORTH);
        add(new JScrollPane(infoArea), BorderLayout.CENTER);

        showCountry((Country) comboBox.getSelectedItem());
        pack();
        setLocationRelativeTo(null);
    }

    public void showCountry(Country country) {
        infoArea.setText(country.getInfo());
    }
}
