package view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class RecomandareDialog extends JDialog {
    private ButtonGroup grup = new ButtonGroup();
    private JPanel optiuni = new JPanel(new GridLayout(2, 2, 8, 8));
    private JComboBox<Integer> cantitate = new JComboBox<>();
    private JCheckBox doarAici;
    private JLabel rezultat = new JLabel();
    private JButton confirma = Tema.actiune("Selectează locurile", new Color(0xB91431));

    public RecomandareDialog(CursePanel panel, String cursa, String initiala, int limita, int selectate) {
        super(SwingUtilities.getWindowAncestor(panel), "Recomandare", ModalityType.APPLICATION_MODAL);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        String[] criterii = {"Cel mai mic preț", "Vedere la start", "Depășiri", "Tribună acoperită"};
        JPanel continut = new JPanel(new BorderLayout(12, 16));
        continut.setBorder(BorderFactory.createEmptyBorder(20, 22, 20, 22));
        rezultat.setForeground(Tema.TEXT);
        rezultat.setPreferredSize(new Dimension(490, 138));
        JButton inchide = Tema.actiune("Închide", new Color(0x384863));
        inchide.addActionListener(e -> dispose());
        for (int i = 1; i <= limita; i++) cantitate.addItem(i);
        cantitate.setSelectedIndex(Math.max(0, Math.min(selectate, limita) - 1));
        cantitate.setPreferredSize(new Dimension(119, 34));
        cantitate.setUI(new javax.swing.plaf.basic.BasicComboBoxUI() {
            @Override protected JButton createArrowButton() {
                return Tema.actiune("▾", new Color(0x414858));
            }
        });
        cantitate.setForeground(Color.WHITE);
        cantitate.setBackground(new Color(0x313744));
        cantitate.setFont(new Font("SansSerif", Font.BOLD, 18));
        cantitate.setRenderer((lista, valoare, index, ales, focus) -> {
            JLabel cifra = new JLabel(String.valueOf(valoare), SwingConstants.CENTER);
            cifra.setFont(cantitate.getFont());
            cifra.setPreferredSize(new Dimension(44, 30));
            cifra.setOpaque(true);
            cifra.setBackground(ales && index >= 0 ? new Color(0xFFD065) : new Color(0x313744));
            cifra.setForeground(ales && index >= 0 ? Color.BLACK : Color.WHITE);
            return cifra;
        });
        doarAici = new JCheckBox("Doar în tribuna " + initiala);
        doarAici.setForeground(Tema.TEXT);
        for (String criteriu : criterii) {
            JRadioButton optiune = new JRadioButton(criteriu);
            optiune.setActionCommand(criteriu);
            optiune.setForeground(Tema.TEXT);
            grup.add(optiune);
            optiuni.add(optiune);
        }
        grup.getElements().nextElement().setSelected(true);
        JPanel numar = new JPanel(new FlowLayout(FlowLayout.LEFT));
        numar.add(new JLabel("Bilete pe același rând"));
        numar.add(cantitate);
        numar.add(doarAici);
        JPanel actiuni = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        actiuni.add(inchide);
        actiuni.add(confirma);
        JPanel sus = new JPanel(new BorderLayout(0, 12));
        sus.add(new JLabel("Ce preferi la " + cursa + "?"), BorderLayout.NORTH);
        sus.add(optiuni);
        sus.add(numar, BorderLayout.SOUTH);
        continut.add(sus, BorderLayout.NORTH);
        continut.add(rezultat);
        continut.add(actiuni, BorderLayout.SOUTH);
        setContentPane(continut);
        getRootPane().setDefaultButton(confirma);
        pack();
        setLocationRelativeTo(panel);
    }

    public void laSchimbare(ActionListener actiune) {
        for (Component component : optiuni.getComponents()) {
            JRadioButton buton = (JRadioButton) component;
            buton.addActionListener(actiune);
        }
        doarAici.addActionListener(actiune);
        cantitate.addActionListener(actiune);
    }

    public String getCriteriu() {
        return grup.getSelection().getActionCommand();
    }

    public int getNumar() {
        return (Integer) cantitate.getSelectedItem();
    }

    public boolean isDoarAici() {
        return doarAici.isSelected();
    }

    public JButton getConfirma() {
        return confirma;
    }

    public void afiseaza(String mesaj, boolean disponibil) {
        rezultat.setText(mesaj);
        confirma.setEnabled(disponibil);
    }
}
