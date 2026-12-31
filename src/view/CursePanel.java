package view;

import model.Tribuna;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class CursePanel extends JPanel {
    private JComboBox<String> tara = new JComboBox<>();
    private JTextField start = new JTextField(9);
    private JTextField sfarsit = new JTextField(9);
    private JButton interval = new JButton("Filtrează");
    private JButton sortare = new JButton("Sortează");
    private JTextField buget = new JTextField(5);
    private JButton aplica = new JButton("Aplică");
    private JButton reset = new JButton("Resetează");
    private DefaultTableModel randuri = new DefaultTableModel(new String[]{"Cursa","Țara","Data"},0);
    private JTable tabel = new JTable(randuri);
    private JLabel titlu = new JLabel();
    private JComboBox<Tribuna> tribuna = new JComboBox<>();
    private JPanel harta = Tema.panou(new FlowLayout());
    private JLabel detalii = new JLabel();
    private JRadioButton zi = new JRadioButton("O zi",true);
    private JRadioButton weekend = new JRadioButton("Weekend");
    private JComboBox<String> zile = new JComboBox<>(new String[]{"Vineri","Sâmbătă","Duminică"});
    private JLabel total = new JLabel();
    private JButton adauga = new JButton("Adaugă în coș");
    private JButton recomanda = new JButton("Recomandă-mi o tribună");

    public CursePanel(JPanel legenda){
        setBackground(Tema.FUNDAL);
        setLayout(new BorderLayout(0,16));
        setBorder(BorderFactory.createEmptyBorder(16,20,20,20));
        add(antet(),BorderLayout.NORTH);

        JPanel continut = new JPanel(new GridLayout(1,2,20,0));
        continut.setBackground(Tema.FUNDAL);
        continut.add(calendar());
        continut.add(locuri(legenda));
        add(continut,BorderLayout.CENTER);
    }

    private JPanel antet(){
        JPanel sus = new JPanel(new BorderLayout());
        sus.setBackground(Tema.FUNDAL);
        JLabel nume = Tema.eticheta("   MotoGP   /   Bilete");
        nume.setFont(new Font("SansSerif",Font.BOLD + Font.ITALIC,26));
        nume.setBorder(BorderFactory.createMatteBorder(0,6,0,0,Tema.ROSU));
        sus.add(nume,BorderLayout.WEST);
        sus.add(Tema.eticheta("SEZONUL 2027"),BorderLayout.EAST);
        return sus;
    }

    private JPanel filtre(){
        Tema.buton(sortare,Tema.CAMP);
        Tema.buton(aplica,Tema.ROSU);
        Tema.buton(reset,Tema.CAMP);
        Tema.buton(interval,Tema.CAMP);
        JPanel filtre = Tema.panou(new GridLayout(5,1));
        JLabel calendar = Tema.eticheta("Calendarul curselor");
        calendar.setFont(new Font("SansSerif",Font.BOLD,20));
        filtre.add(calendar);
        JPanel taraSiSortare = Tema.panou(new FlowLayout(FlowLayout.LEFT));
        taraSiSortare.add(Tema.eticheta("Țara"));
        taraSiSortare.add(tara);
        taraSiSortare.add(sortare);
        JPanel pret = Tema.panou(new FlowLayout(FlowLayout.LEFT));
        pret.add(Tema.eticheta("Maxim / bilet (€)"));
        pret.add(buget);
        pret.add(aplica);
        pret.add(reset);
        JPanel date = Tema.panou(new FlowLayout(FlowLayout.LEFT));
        date.add(Tema.eticheta("De la"));
        date.add(start);
        date.add(Tema.eticheta("până la"));
        date.add(sfarsit);
        date.add(interval);
        filtre.add(taraSiSortare);
        filtre.add(pret);
        filtre.add(date);
        filtre.add(Tema.eticheta("   Format dată: AAAA-LL-ZZ   •   Exemplu: 2027-04-25"));
        return filtre;
    }

    private JPanel calendar(){
        JPanel stanga = Tema.panou(new BorderLayout());
        tabel.setBackground(Tema.PANOU);
        tabel.setForeground(Color.WHITE);
        tabel.setSelectionBackground(Tema.ROSU);
        tabel.setSelectionForeground(Color.WHITE);
        tabel.setGridColor(Tema.CAMP);
        tabel.setFillsViewportHeight(true);
        tabel.getTableHeader().setReorderingAllowed(false);
        stanga.setBorder(BorderFactory.createEmptyBorder(12,12,12,12));
        stanga.add(filtre(),BorderLayout.NORTH);
        tabel.setDefaultEditor(Object.class,null);
        tabel.setRowHeight(44);
        tabel.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabel.getColumnModel().getColumn(0).setPreferredWidth(210);
        stanga.add(new JScrollPane(tabel));
        return stanga;
    }

    private JPanel locuri(JPanel legenda){
        titlu.setForeground(Color.WHITE);
        JPanel dreapta = Tema.panou(new BorderLayout(0,10));
        dreapta.setBorder(BorderFactory.createEmptyBorder(12,12,12,12));
        JPanel sus = Tema.panou(new GridLayout(2,1));
        titlu.setFont(new Font("SansSerif",Font.BOLD,20));
        sus.add(titlu);
        JPanel lista = Tema.panou(new BorderLayout(12,0));
        lista.add(Tema.eticheta("Tribuna"),BorderLayout.WEST);
        lista.add(tribuna);
        sus.add(lista);
        dreapta.add(sus,BorderLayout.NORTH);
        dreapta.add(harta);
        dreapta.add(optiuniBilet(legenda),BorderLayout.SOUTH);
        return dreapta;
    }

    private JPanel optiuniBilet(JPanel legenda){
        Tema.buton(adauga,Tema.ROSU);
        Tema.buton(recomanda,Tema.CAMP);
        total.setForeground(Color.WHITE);
        detalii.setForeground(Color.WHITE);
        total.setFont(new Font("SansSerif",Font.BOLD,17));
        zi.setBackground(Tema.PANOU);
        weekend.setBackground(Tema.PANOU);
        zi.setForeground(Color.WHITE);
        weekend.setForeground(Color.WHITE);
        JPanel jos = Tema.panou(new GridLayout(5,1));
        jos.add(legenda);
        jos.add(detalii);
        ButtonGroup tip = new ButtonGroup();
        tip.add(zi);
        tip.add(weekend);
        zile.setSelectedIndex(2);
        JPanel perioada = Tema.panou(new FlowLayout());
        perioada.add(zi);
        perioada.add(zile);
        perioada.add(weekend);
        jos.add(perioada);
        jos.add(total);
        JPanel butoane = Tema.panou(new FlowLayout());
        butoane.add(adauga);
        butoane.add(recomanda);
        jos.add(butoane);
        return jos;
    }

    public JButton butonLoc(String nume){
        JButton b = new JButton(nume);
        b.setContentAreaFilled(false);
        b.setOpaque(true);
        b.setForeground(Color.BLACK);
        b.setFocusPainted(false);
        b.setFont(new Font("SansSerif",Font.BOLD,14));
        b.setBorderPainted(false);
        b.setMargin(new Insets(0,0,0,0));
        return b;
    }

    public void blocheazaLoc(JButton b, boolean ocupat){
        JLabel numar = new JLabel(b.getText(),SwingConstants.CENTER);
        numar.setFont(b.getFont());
        if(ocupat){
            b.setBackground(LegendaLocuri.OCUPAT);
            numar.setForeground(Color.WHITE);
        } else {
            b.setBackground(LegendaLocuri.IN_COS);
            numar.setForeground(Color.BLACK);
        }
        b.getAccessibleContext().setAccessibleName(b.getText());
        b.setText("");
        b.setLayout(new BorderLayout());
        b.add(numar);
        b.setEnabled(false);
    }

    public void activeazaAdaugare(boolean activ){
        adauga.setEnabled(activ);
        if(activ) adauga.setBackground(Tema.ROSU);
        else adauga.setBackground(Color.LIGHT_GRAY);
    }

    public JTextField getStart(){ return start; }
    public JTextField getSfarsit(){ return sfarsit; }
    public JButton getInterval(){ return interval; }
    public JComboBox<String> getTara(){ return tara; }
    public JButton getSortare(){ return sortare; }
    public JTextField getBuget(){ return buget; }
    public JButton getAplica(){ return aplica; }
    public JButton getReset(){ return reset; }
    public JTable getTabel(){ return tabel; }
    public DefaultTableModel getRanduri(){ return randuri; }
    public JLabel getTitlu(){ return titlu; }
    public JComboBox<Tribuna> getTribuna(){ return tribuna; }
    public JPanel getHarta(){ return harta; }
    public JLabel getDetalii(){ return detalii; }
    public JRadioButton getWeekend(){ return weekend; }
    public JComboBox<String> getZile(){ return zile; }
    public JLabel getTotal(){ return total; }
    public JButton getAdauga(){ return adauga; }
    public JButton getRecomanda(){ return recomanda; }
}
