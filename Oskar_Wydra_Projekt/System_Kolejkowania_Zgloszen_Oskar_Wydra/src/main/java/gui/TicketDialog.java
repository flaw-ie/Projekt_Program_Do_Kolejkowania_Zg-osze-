// ===== TicketDialog.java =====
package gui;


import javax.swing.*;
import java.awt.*;


public class TicketDialog extends JDialog {


    public TicketDialog() {
        setTitle("Nowe zgłoszenie");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());


        JPanel panel = new JPanel(new GridLayout(3, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));


        JTextField titleField = new JTextField();
        JTextArea descArea = new JTextArea();
        JComboBox<String> statusBox = new JComboBox<>(new String[]{"Nowe", "W trakcie", "Zamknięte"});


        panel.add(new JLabel("Tytuł:"));
        panel.add(titleField);
        panel.add(new JLabel("Opis:"));
        panel.add(new JScrollPane(descArea));
        panel.add(new JLabel("Status:"));
        panel.add(statusBox);


        add(panel, BorderLayout.CENTER);


        JButton save = new JButton("Zapisz");
        save.setBackground(new Color(30, 136, 229));
        save.setForeground(Color.WHITE);
        save.setFocusPainted(false);


        add(save, BorderLayout.SOUTH);
        setVisible(true);
    }
}