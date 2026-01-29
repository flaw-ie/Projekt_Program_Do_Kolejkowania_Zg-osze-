package gui;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {

    private DashboardPanel dashboardPanel;
    private TicketPanel ticketsPanel;

    private CardLayout cardLayout;
    private JPanel contentPanel;

    public MainFrame() {
        setTitle("HelpDesk System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setLayout(new BorderLayout());

        // ===== PANELS =====
        dashboardPanel = new DashboardPanel();
        ticketsPanel = new TicketPanel();

        cardLayout = new CardLayout();
        contentPanel = new JPanel(cardLayout);


        contentPanel.add(dashboardPanel, "dashboard");
        contentPanel.add(ticketsPanel, "tickets");

        add(new SideMenuPanel(this), BorderLayout.WEST);
        add(contentPanel, BorderLayout.CENTER);

        setVisible(true);
    }

    public void showPanel(String name) {
        cardLayout.show(contentPanel, name);

        if (name.equals("dashboard")) {
            dashboardPanel.hideTable();
            dashboardPanel.refreshStats();
        }
    }


    public DashboardPanel getDashboardPanel() {
        return dashboardPanel;
    }



    public static void main(String[] args) {
        SwingUtilities.invokeLater(MainFrame::new);
    }
}
