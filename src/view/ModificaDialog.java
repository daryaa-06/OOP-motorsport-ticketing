package view;

import javax.swing.*;
import java.awt.*;

public class ModificaDialog extends JDialog {
    private JComboBox<Object> tribune = new JComboBox<>();
    private JComboBox<Object> locuri = new JComboBox<>();
    private JComboBox<String> zile = new JComboBox<>(new String[]{"Vineri", "Sâmbătă", "Duminică"});
    private JLabel pret = new JLabel();
    private JButton confirma = new JButton("Confirmă");

    public ModificaDialog(Window parinte, String titlu, boolean oZi) {
        super(parinte, titlu);
        setModal(true);
        JPanel p = Tema.panou(new GridLayout(0, 2, 12, 12));
        p.setBorder(BorderFactory.createEmptyBorder(22, 22, 22, 22));
        p.add(Tema.eticheta("Tribună"));
        p.add(tribune);
        p.add(Tema.eticheta("Loc"));
        p.add(locuri);
        if (oZi) {
            p.add(Tema.eticheta("Zi"));
            p.add(zile);
        }
        p.add(Tema.eticheta("Preț nou"));
        p.add(pret);
        JButton renunta = new JButton("Renunță");
        renunta.addActionListener(e -> dispose());
        p.add(renunta);
        p.add(confirma);
        Tema.buton(confirma,Tema.ROSU);
        Tema.buton(renunta,Tema.CAMP);
        pret.setForeground(Color.WHITE);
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
