package view;

import javax.swing.*;
import java.awt.*;

public class ModificaDialog extends JDialog {
    private JComboBox<Object> tribune = new JComboBox<>();
    private JComboBox<Object> locuri = new JComboBox<>();
    private JComboBox<String> zile = new JComboBox<>(new String[]{"Vineri", "Sâmbătă", "Duminică"});
    private JLabel pret = new JLabel();
    private JButton confirma = Tema.buton("Confirmă");

    public ModificaDialog(Window parinte, String titlu, boolean oZi) {
        super(parinte, titlu, ModalityType.APPLICATION_MODAL);
        JPanel p = new JPanel(new GridLayout(0, 2, 12, 12));
        p.setBorder(BorderFactory.createEmptyBorder(22, 22, 22, 22));
        p.add(new JLabel("Tribună"));
        p.add(tribune);
        p.add(new JLabel("Loc"));
        p.add(locuri);
        if (oZi) {
            p.add(new JLabel("Zi"));
            p.add(zile);
        }
        p.add(new JLabel("Preț nou"));
        p.add(pret);
        JButton renunta = new JButton("Renunță");
        renunta.addActionListener(e -> dispose());
        p.add(renunta);
        p.add(confirma);
        setContentPane(p);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        pack();
        setSize(Math.max(440, getWidth()), getHeight());
        setLocationRelativeTo(parinte);
    }

    public JComboBox<Object> getTribune() { return tribune; }
    public JComboBox<Object> getLocuri() { return locuri; }
    public JComboBox<String> getZile() { return zile; }
    public JLabel getPret() { return pret; }
    public JButton getConfirma() { return confirma; }
}
