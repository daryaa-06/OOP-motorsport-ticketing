package view;

import javax.swing.*;

public class MainFrame extends JFrame {
    private JTabbedPane taburi = new JTabbedPane();
    public JTabbedPane getTaburi() { return taburi; }

    public MainFrame(JPanel curse, JPanel cos, JPanel bilete) {
        super("MotoGP Tickets");

        taburi.addTab("Curse", curse);
        taburi.addTab("Coș", cos);
        taburi.addTab("Biletele mele", bilete);
        setContentPane(taburi);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setMinimumSize(new java.awt.Dimension(1080, 700));
        setSize(1160, 740);
        setLocationRelativeTo(null);
    }
}
