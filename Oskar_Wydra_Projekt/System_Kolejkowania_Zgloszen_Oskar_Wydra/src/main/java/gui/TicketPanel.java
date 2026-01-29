package gui;

import entity.Status;
import service.TicketService;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class TicketPanel extends JPanel {

    private TicketService service = new TicketService();

    private JComboBox<Status> statusBox;
    private JTextField titleField;
    private JTextArea descArea;

    public TicketPanel() {
        setLayout(new BorderLayout());
        setBackground(new Color(240, 244, 248));

        // ===== FORM PANEL CENTER =====
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(new EmptyBorder(40, 100, 40, 100));
        formPanel.setBackground(getBackground());

        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(10, 10, 10, 10);
        c.fill = GridBagConstraints.HORIZONTAL;
        c.weightx = 1;

        Font labelFont = new Font("Segoe UI", Font.BOLD, 15);

        // STATUS
        JLabel statusLabel = new JLabel("Status zgłoszenia");
        statusLabel.setFont(labelFont);

        statusBox = new JComboBox<>(Status.values());
        statusBox.setPreferredSize(new Dimension(300, 30));

        c.gridx = 0; c.gridy = 0;
        formPanel.add(statusLabel, c);

        c.gridx = 1;
        formPanel.add(statusBox, c);

        // TYTUŁ
        JLabel titleLabel = new JLabel("Tytuł zgłoszenia");
        titleLabel.setFont(labelFont);

        titleField = new JTextField();
        titleField.setPreferredSize(new Dimension(500, 30));

        c.gridx = 0; c.gridy = 1;
        formPanel.add(titleLabel, c);

        c.gridx = 1;
        formPanel.add(titleField, c);

        // OPIS
        JLabel descLabel = new JLabel("Opis zgłoszenia");
        descLabel.setFont(labelFont);

        descArea = new JTextArea(6, 40);
        descArea.setLineWrap(true);
        descArea.setWrapStyleWord(true);

        JScrollPane descScroll = new JScrollPane(descArea);

        c.gridx = 0; c.gridy = 2;
        c.anchor = GridBagConstraints.NORTH;
        formPanel.add(descLabel, c);

        c.gridx = 1;
        c.fill = GridBagConstraints.BOTH;
        c.weighty = 1;
        formPanel.add(descScroll, c);

        add(formPanel, BorderLayout.CENTER);

        // ===== BOTTOM BUTTON PANEL =====
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bottomPanel.setBorder(new EmptyBorder(10, 20, 20, 20));
        bottomPanel.setBackground(getBackground());

        JButton addButton = new JButton("➕ Dodaj zgłoszenie");
        addButton.setFont(new Font("Segoe UI", Font.BOLD, 16));
        addButton.setBackground(new Color(33, 150, 243));
        addButton.setForeground(Color.WHITE);
        addButton.setFocusPainted(false);
        addButton.setPreferredSize(new Dimension(220, 45));

        addButton.addActionListener(e -> addTicket());

        bottomPanel.add(addButton);
        add(bottomPanel, BorderLayout.SOUTH);
    }

    private void addTicket() {
        String title = titleField.getText();
        String desc = descArea.getText();
        Status status = (Status) statusBox.getSelectedItem();

        if (title == null || title.trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Podaj tytuł zgłoszenia!");
            return;
        }

        service.createTicket(title, desc, status);
        JOptionPane.showMessageDialog(this, "Zgłoszenie dodane!");

        titleField.setText("");
        descArea.setText("");
    }
}
