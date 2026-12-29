package view;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class CursePanel extends JPanel {
    private JComboBox<String> tara = new JComboBox<>();
    private JButton sortare = Tema.buton("Sortează");
    private JTextField buget = new JTextField(5);
    private JButton aplica = Tema.buton("Aplică");
    private JButton reset = Tema.buton("Resetează");
    private JLabel mesaj = new JLabel(" ");
    private JLabel total = new JLabel();
    private JLabel titlu = new JLabel();

    public JTextField getBuget() { return buget; }
    public JButton getAplica() { return aplica; }
    public JButton getReset() { return reset; }
    public JLabel getMesaj() { return mesaj; }
    public JLabel getTotal() { return total; }
    public JLabel getTitlu() { return titlu; }
    private JTable tabel = new JTable(new DefaultTableModel(new String[]{"Cursa", "Țara", "Data"}, 0) {
        public boolean isCellEditable(int r, int c) { return false; }
    });
    private JComboBox<Object> tribuna = new JComboBox<>();
    private JPanel harta = new JPanel();
    private JLabel detalii = new JLabel();
    private JRadioButton zi = new JRadioButton("O zi", true);
    private JRadioButton weekend = new JRadioButton("Weekend");
    private JComboBox<String> zile = new JComboBox<>(new String[]{"Vineri", "Sâmbătă", "Duminică"});
    private JButton adauga = Tema.actiune("Adaugă în coș", new Color(0xB91431));
    private JButton recomanda = Tema.actiune("Recomandă-mi o tribună", new Color(0x384863));

    private JPanel linie(Component... elemente) {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 6));
        for (Component element : elemente) panel.add(element);
        return panel;
    }

    public CursePanel(JPanel legenda) {
        super(new BorderLayout(0, 20));
        setBackground(Tema.FUNDAL);
        reset.setBackground(new Color(0x414858));
        for (JComboBox<?> lista : new JComboBox<?>[]{tara, tribuna, zile}) {
            lista.setUI(new javax.swing.plaf.basic.BasicComboBoxUI() {
                @Override protected JButton createArrowButton() {
                    JButton sageata = Tema.buton("▾");
                    sageata.setBackground(new Color(0x414858));
                    return sageata;
                }
            });
            lista.setPreferredSize(new Dimension(142, 30));
            lista.setBackground(new Color(0x313744));
            lista.setForeground(Tema.TEXT);
            lista.setBorder(BorderFactory.createEmptyBorder(0, 6, 0, 0));
        }
        tabel.setSelectionBackground(new Color(0x962339));
        tabel.setSelectionForeground(Tema.TEXT);
        DefaultTableCellRenderer cap = new DefaultTableCellRenderer();
        cap.setBackground(new Color(0x313744));
        cap.setForeground(Tema.TEXT);
        cap.setBorder(BorderFactory.createEmptyBorder(6, 5, 6, 5));
        tabel.getTableHeader().setDefaultRenderer(cap);
        tabel.getTableHeader().setPreferredSize(new Dimension(0, 32));
        setBorder(BorderFactory.createEmptyBorder(20, 24, 24, 24));
        JPanel antet = new JPanel(new BorderLayout());
        antet.setOpaque(false);
        JLabel marca = new JLabel("  MotoGP   /   Bilete");
        marca.setFont(new Font("SansSerif", Font.BOLD | Font.ITALIC, 26));
        marca.setBorder(BorderFactory.createMatteBorder(0, 6, 0, 0, Tema.ACCENT));
        antet.add(marca);
        antet.add(new JLabel("SEZONUL  2027"), BorderLayout.EAST);
        add(antet, BorderLayout.NORTH);
        JPanel continut = new JPanel(new GridLayout(1, 2, 20, 0));
        continut.setOpaque(false);
        add(continut);
        JPanel stanga = new JPanel(new BorderLayout(0, 10));
        stanga.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));
        JPanel filtre = new JPanel(new GridLayout(3, 1));
        JLabel calendar = new JLabel("Calendarul curselor");
        calendar.setFont(marca.getFont().deriveFont(Font.BOLD, 20f));
        filtre.add(linie(calendar));
        filtre.add(linie(new JLabel("Țara"), tara, sortare));
        buget.setToolTipText("Preț maxim pentru un bilet. Lasă gol pentru toate prețurile.");
        filtre.add(linie(new JLabel("Maxim / bilet (€)"), buget, aplica, reset));
        stanga.add(filtre, BorderLayout.NORTH);
        tabel.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabel.setRowHeight(48);
        tabel.setShowGrid(false);
        tabel.getColumnModel().getColumn(0).setPreferredWidth(215);
        tabel.getColumnModel().getColumn(2).setPreferredWidth(105);
        tabel.getTableHeader().setReorderingAllowed(false);
        JScrollPane lista = new JScrollPane(tabel);
        lista.setBorder(null);
        lista.getViewport().setBackground(Tema.CARD);
        stanga.add(lista);
        stanga.add(mesaj, BorderLayout.SOUTH);
        continut.add(stanga);

        JPanel dreapta = new JPanel(new BorderLayout(0, 10));
        dreapta.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));
        tribuna.setPreferredSize(new Dimension(206, 30));
        titlu.setFont(calendar.getFont().deriveFont(17f));
        JPanel sus = new JPanel(new GridLayout(2, 1));
        sus.add(linie(titlu));
        sus.add(linie(new JLabel("Tribuna"), tribuna));
        dreapta.add(sus, BorderLayout.NORTH);
        dreapta.add(harta);
        ButtonGroup tip = new ButtonGroup();
        tip.add(zi);
        tip.add(weekend);
        zile.setSelectedIndex(2);
        JPanel jos = new JPanel(new GridLayout(5, 1));
        jos.add(legenda);
        jos.add(linie(detalii));
        jos.add(linie(zi, zile, weekend));
        total.setFont(calendar.getFont());
        jos.add(linie(total));
        jos.add(linie(adauga, recomanda));
        dreapta.add(jos, BorderLayout.SOUTH);
        continut.add(dreapta);
    }

    public JComboBox<String> getTara() { return tara; }
    public JButton getSortare() { return sortare; }
    public JTable getTabel() { return tabel; }
    public JComboBox<Object> getTribuna() { return tribuna; }
    public JPanel getHarta() { return harta; }
    public JLabel getDetalii() { return detalii; }
    public JRadioButton getWeekend() { return weekend; }
    public JComboBox<String> getZile() { return zile; }
    public JButton getAdauga() { return adauga; }
    public JButton getRecomanda() { return recomanda; }
}
