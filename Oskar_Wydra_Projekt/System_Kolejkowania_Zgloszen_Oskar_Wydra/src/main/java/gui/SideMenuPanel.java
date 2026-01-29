package gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class SideMenuPanel extends JPanel {

    private MainFrame frame;

    private final Color BG = new Color(24, 28, 36);
    private final Color BTN = new Color(36, 41, 54);
    private final Color BTN_HOVER = new Color(52, 61, 80);

    public SideMenuPanel(MainFrame frame) {
        this.frame = frame;

        setPreferredSize(new Dimension(240, 0));
        setBackground(BG);
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

        add(Box.createVerticalStrut(20));

        JLabel title = new JLabel("System kolejkowania zgłoszeń");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Segoe UI", Font.BOLD, 16));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        add(title);

        add(Box.createVerticalStrut(35));

        JButton dashboardBtn = createMainButton("Dashboard");
        dashboardBtn.addActionListener(e -> frame.showPanel("dashboard"));
        add(dashboardBtn);

        JButton ticketsBtn = createMainButton("Zgłoszenia");
        ticketsBtn.addActionListener(e -> frame.showPanel("tickets"));
        add(ticketsBtn);

        add(Box.createVerticalStrut(30));

        JLabel statsLabel = new JLabel("Statystyki");
        statsLabel.setForeground(Color.WHITE);
        statsLabel.setFont(new Font("Segoe UI", Font.BOLD, 15));
        statsLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        statsLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));
        add(statsLabel);

        // ===== STAT BUTTONS FILTER TABLE =====
        add(createStatButton("Wszystkie", () -> {
            frame.showPanel("dashboard");
            frame.getDashboardPanel().showAllTickets();
        }));

        add(createStatButton("Nowe", () -> {
            frame.showPanel("dashboard");
            frame.getDashboardPanel().showNewTickets();
        }));

        add(createStatButton("Zamknięte", () -> {
            frame.showPanel("dashboard");
            frame.getDashboardPanel().showClosedTickets();
        }));
    }

    private JButton createMainButton(String text) {
        JButton b = new JButton(text);
        b.setMaximumSize(new Dimension(200, 45));
        b.setBackground(BTN);
        b.setForeground(Color.WHITE);
        b.setFocusPainted(false);
        b.setFont(new Font("Segoe UI", Font.BOLD, 14));
        b.setAlignmentX(Component.CENTER_ALIGNMENT);
        b.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));

        addHoverEffect(b);
        return b;
    }

    private JButton createStatButton(String text, Runnable action) {
        JButton b = new JButton(text);
        b.setMaximumSize(new Dimension(180, 35));
        b.setBackground(BTN);
        b.setForeground(Color.LIGHT_GRAY);
        b.setFocusPainted(false);
        b.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        b.setAlignmentX(Component.CENTER_ALIGNMENT);
        b.setBorder(BorderFactory.createEmptyBorder(5, 15, 5, 15));
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));

        b.addActionListener(e -> action.run());

        addHoverEffect(b);
        return b;
    }

    private void addHoverEffect(JButton b) {
        b.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                b.setBackground(BTN_HOVER);
            }
            public void mouseExited(MouseEvent e) {
                b.setBackground(BTN);
            }
        });
    }
}
