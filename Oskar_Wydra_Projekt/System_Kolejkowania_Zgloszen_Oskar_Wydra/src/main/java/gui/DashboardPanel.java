package gui;

import entity.Status;
import entity.Ticket;
import service.TicketService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;

public class DashboardPanel extends JPanel {

    private JLabel allLabel;
    private JLabel openLabel;
    private JLabel closedLabel;

    private JTable table;
    private DefaultTableModel model;
    private JScrollPane scroll;

    private TicketService service = new TicketService();

    public DashboardPanel() {
        setBackground(new Color(220, 235, 255));
        setLayout(new BorderLayout());

        // ===== STATS PANEL =====
        JPanel statsPanel = new JPanel();
        statsPanel.setBackground(new Color(220, 235, 255));
        statsPanel.setLayout(new GridLayout(1, 3, 80, 0));
        statsPanel.setBorder(BorderFactory.createEmptyBorder(40, 150, 40, 150));

        JPanel allPanel = createStat("Wszystkie zgłoszenia");
        JPanel openPanel = createStat("Nowe zgłoszenia");
        JPanel closedPanel = createStat("Zamknięte zgłoszenia");

        allLabel = (JLabel) allPanel.getComponent(0);
        openLabel = (JLabel) openPanel.getComponent(0);
        closedLabel = (JLabel) closedPanel.getComponent(0);

        statsPanel.add(allPanel);
        statsPanel.add(openPanel);
        statsPanel.add(closedPanel);

        add(statsPanel, BorderLayout.NORTH);

        // ===== TABLE =====
        String[] cols = {"ID", "Status", "Tytuł", "Opis"};
        model = new DefaultTableModel(cols, 0);
        table = new JTable(model);
        table.setRowHeight(25);

        scroll = new JScrollPane(table);
        scroll.setBorder(BorderFactory.createEmptyBorder(10, 50, 20, 50));
        scroll.setVisible(false);

        add(scroll, BorderLayout.CENTER);

        // ===== CRUD BUTTONS =====
        JPanel crudPanel = new JPanel();
        crudPanel.setBackground(new Color(220, 235, 255));

        JButton editBtn = new JButton("✏ Edytuj");
        JButton deleteBtn = new JButton("🗑 Usuń");

        crudPanel.add(editBtn);
        crudPanel.add(deleteBtn);

        add(crudPanel, BorderLayout.SOUTH);

        // ===== EVENTS =====
        allLabel.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                showAllTickets();
            }
        });

        openLabel.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                showNewTickets();
            }
        });

        closedLabel.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                showClosedTickets();
            }
        });

        // DELETE
        deleteBtn.addActionListener(e -> deleteSelectedTicket());

        // EDIT
        editBtn.addActionListener(e -> editSelectedTicket());

        refreshStats();
    }

    // ===== STAT BLOCK =====
    private JPanel createStat(String name) {
        JPanel panel = new JPanel();
        panel.setBackground(new Color(220, 235, 255));
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        JLabel value = new JLabel("0");
        value.setFont(new Font("Segoe UI", Font.BOLD, 60));
        value.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel label = new JLabel(name);
        label.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        label.setForeground(Color.GRAY);
        label.setAlignmentX(Component.CENTER_ALIGNMENT);

        panel.add(value);
        panel.add(Box.createVerticalStrut(10));
        panel.add(label);

        return panel;
    }

    // ===== LOAD TABLE DATA =====
    private void loadTickets(List<Ticket> tickets) {
        model.setRowCount(0);

        for (Ticket t : tickets) {
            model.addRow(new Object[]{
                    t.getId(),
                    t.getStatus(),
                    t.getTitle(),
                    t.getDescription()
            });
        }

        scroll.setVisible(true);
        revalidate();
        repaint();
    }

    // ===== STATS =====
    public void refreshStats() {
        allLabel.setText(String.valueOf(service.countAll()));
        openLabel.setText(String.valueOf(service.countByStatus(Status.NOWE)));
        closedLabel.setText(String.valueOf(service.countByStatus(Status.ZAMKNIETE)));
    }

    // ===== FILTERS =====
    public void showAllTickets() {
        loadTickets(service.getAllTickets());
    }

    public void showNewTickets() {
        loadTickets(service.getTicketsByStatus(Status.NOWE));
    }

    public void showClosedTickets() {
        loadTickets(service.getTicketsByStatus(Status.ZAMKNIETE));
    }

    public void hideTable() {
        scroll.setVisible(false);
    }

    // ===== DELETE =====
    private void deleteSelectedTicket() {
        int row = table.getSelectedRow();
        if (row == -1) return;

        Long id = (Long) model.getValueAt(row, 0);

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Usunąć zgłoszenie ID=" + id + "?",
                "Potwierdzenie",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {
            service.deleteTicket(id);
            refreshStats();
            showAllTickets();
        }
    }

    // ===== EDIT =====
    private void editSelectedTicket() {
        int row = table.getSelectedRow();
        if (row == -1) return;

        Long id = (Long) model.getValueAt(row, 0);
        Ticket t = service.getById(id);

        String newTitle = JOptionPane.showInputDialog(this, "Tytuł:", t.getTitle());
        String newDesc = JOptionPane.showInputDialog(this, "Opis:", t.getDescription());

        Status newStatus = (Status) JOptionPane.showInputDialog(
                this,
                "Status:",
                "Zmień status",
                JOptionPane.QUESTION_MESSAGE,
                null,
                Status.values(),
                t.getStatus()
        );

        if (newTitle != null) t.setTitle(newTitle);
        if (newDesc != null) t.setDescription(newDesc);
        if (newStatus != null) t.setStatus(newStatus);

        service.updateTicket(t);

        refreshStats();
        showAllTickets();
    }
}
