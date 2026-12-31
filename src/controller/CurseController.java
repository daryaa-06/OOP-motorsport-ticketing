package controller;

import model.*;
import view.*;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.HashSet;


public class CurseController {
    private DataStore date;
    private CursePanel panel;
    private Cos cos;
    private Cursa cursa;
    private Tribuna tribuna;
    private HashSet<Loc> selectie = new HashSet<>();
    private boolean incarcLista;
    private double buget = 0;
    private ArrayList<Cursa> interval;
    private CosController cosController;

    public CurseController(DataStore date, CursePanel panel, Cos cos, CosController cosController){
        this.cosController = cosController;
        this.date = date;
        this.panel = panel;
        this.cos = cos;
        incarcaTari();
        leagaButoane();
        afiseazaCurse();
    }

    private void incarcaTari(){
        panel.getTara().addItem("Toate");
        ArrayList<String> tari = new ArrayList<>();
        for(Cursa c : date.getCurse()){
            if(!tari.contains(c.getTara())){
                tari.add(c.getTara());
                panel.getTara().addItem(c.getTara());
            }
        }
    }

    private void leagaButoane(){
        panel.getTara().addActionListener(e -> afiseazaCurse());
        panel.getSortare().addActionListener(e -> {
            date.sorteazaCurse();
            afiseazaCurse();
        });
        panel.getAplica().addActionListener(e -> aplicaFiltre());
        panel.getBuget().addActionListener(e -> aplicaFiltre());
        panel.getInterval().addActionListener(e -> aplicaFiltre());
        panel.getReset().addActionListener(e -> reseteazaFiltre());
        panel.getTabel().getSelectionModel().addListSelectionListener(e -> {
            if(!incarcLista && !e.getValueIsAdjusting()) afiseazaTribune();
        });
        panel.getTribuna().addActionListener(e -> {
            if(!incarcLista) schimbaTribuna();
        });
        panel.getWeekend().addItemListener(e -> {
            panel.getZile().setEnabled(!panel.getWeekend().isSelected());
            actualizeazaPret();
        });
        panel.getZile().addActionListener(e -> actualizeazaPret());
        panel.getAdauga().addActionListener(e -> adaugaInCos());
        panel.getRecomanda().addActionListener(e -> recomanda());
    }

    private void reseteazaFiltre(){
        panel.getBuget().setText("");
        panel.getStart().setText("");
        panel.getSfarsit().setText("");
        interval = null;
        buget = 0;
        panel.getTara().setSelectedIndex(0);
    }

    private String tip(){
        if(panel.getWeekend().isSelected()) return "Weekend";
        if(panel.getZile().getSelectedIndex()==0) return "Vineri";
        if(panel.getZile().getSelectedIndex()==1) return "Sambata";
        return "Duminica";
    }

    private double pret(Tribuna t){
        try {
            if(tip().equals("Weekend")) return CalculatorPret.pretWeekend(t);
            return CalculatorPret.pretCurent(t,tip());
        } catch(ExceptieDateInvalide e){
            JOptionPane.showMessageDialog(panel,e.getMessage());
            return 0;
        }
    }

    private double citesteBuget() throws ExceptieDateInvalide {
        String text = panel.getBuget().getText().trim().replace(',','.');
        if(text.isEmpty()) return 0;
        try {
            double suma = Double.parseDouble(text);
            if(suma<=0 || !Double.isFinite(suma))
                throw new ExceptieDateInvalide("Prețul trebuie să fie pozitiv.");
            return suma;
        } catch(NumberFormatException e){
            throw new ExceptieDateInvalide("Introdu o sumă în euro, de exemplu 100,50.");
        }
    }

    private void aplicaFiltre(){
        String deLa = panel.getStart().getText().trim();
        String panaLa = panel.getSfarsit().getText().trim();
        try {
            double suma = citesteBuget();
            ArrayList<Cursa> rezultat = null;
            if(!deLa.isEmpty() || !panaLa.isEmpty()){
                if(deLa.isEmpty() || panaLa.isEmpty())
                    throw new ExceptieDateInvalide("Completează ambele date.");
                LocalDate prima = LocalDate.parse(deLa);
                LocalDate ultima = LocalDate.parse(panaLa);
                rezultat = date.filtreazaCurse(prima,ultima);
            }
            interval = rezultat;
            buget = suma;
            afiseazaCurse();
        } catch(DateTimeParseException e){
            JOptionPane.showMessageDialog(panel,"Verifică datele. Exemplu: 2027-04-25.");
        } catch(ExceptieDateInvalide e){
            JOptionPane.showMessageDialog(panel,e.getMessage());
        }
    }

    private boolean disponibila(Tribuna t){
        if(buget>0 && pret(t)>buget) return false;
        for(Loc loc : t.getLocuriLibere()){
            if(!t.inCos(loc,cos)) return true;
        }
        return false;
    }

    private boolean areLocuri(Cursa c){
        for(Tribuna t : c.getTribune().values()){
            if(disponibila(t)) return true;
        }
        return false;
    }

    private void afiseazaCurse(){
        ArrayList<Cursa> lista = date.getCurse();
        if(panel.getTara().getSelectedIndex()>0)
            lista = date.filtreazaCurse((String) panel.getTara().getSelectedItem());

        //se schimba selectia cand se goleste tabelul
        incarcLista = true;
        panel.getRanduri().setRowCount(0);
        int rand = 0;
        for(Cursa c : lista){
            if(interval!=null && !interval.contains(c)) continue;
            if(buget>0 && !areLocuri(c)) continue;
            if(c==cursa) rand = panel.getRanduri().getRowCount();
            panel.getRanduri().addRow(new Object[]{c,c.getTara(),c.getData()});
        }
        if(panel.getRanduri().getRowCount()>0)
            panel.getTabel().setRowSelectionInterval(rand,rand);
        incarcLista = false;
        afiseazaTribune();
    }

    private void afiseazaTribune(){
        incarcLista = true;
        panel.getTribuna().removeAllItems();
        int rand = panel.getTabel().getSelectedRow();
        cursa = null;
        if(rand>=0){
            cursa = (Cursa) panel.getRanduri().getValueAt(rand,0);
            for(Tribuna t : cursa.getTribune().values()){
                if(buget==0 || disponibila(t)){
                    panel.getTribuna().addItem(t);
                    if(t==tribuna) selecteazaTribuna(t);
                }
            }
        }
        incarcLista = false;
        schimbaTribuna();
    }

    private void schimbaTribuna(){
        Tribuna aleasa = (Tribuna) panel.getTribuna().getSelectedItem();
        if(aleasa!=tribuna) selectie.clear();
        tribuna = aleasa;
        afiseazaLocuri();
    }

    private void recomanda(){
        if(cursa==null) return;
        try {
            double suma = citesteBuget();
            if(suma!=buget){
                buget = suma;
                reimprospateaza();
                if(cursa==null){
                    JOptionPane.showMessageDialog(panel,"Nu sunt locuri disponibile în acest buget.");
                    return;
                }
            }
            Preferinte optiuni = new Preferinte();
            String perioada = "Weekend";
            if(!panel.getWeekend().isSelected()) perioada = panel.getZile().getSelectedItem().toString();
            if(!optiuni.deschide(panel,cursa.getNume(),perioada,buget)) return;

            //locurile din cos nu sunt inca ocupate
            Cursa oferta = new Cursa(cursa.getNume(),cursa.getTara(),cursa.getData());
            for(Tribuna candidata : cursa.getTribune().values()){
                if(!disponibila(candidata)) continue;
                oferta.adaugaTribuna(candidata);
                if(buget==0 && pret(candidata)>suma)
                    suma = pret(candidata);
            }
            if(oferta.getTribune().isEmpty()){
                JOptionPane.showMessageDialog(panel,"Nu mai sunt locuri disponibile.");
                return;
            }
            Tribuna t = RecomandareTribuna.recomanda(oferta,suma,tip(),
                    optiuni.isStart(),optiuni.isDepasiri(),optiuni.isAcoperita());
            if(t==null){
                JOptionPane.showMessageDialog(panel,"Nu sunt locuri disponibile în acest buget.");
                return;
            }
            int libere = 0;
            for(Loc loc : t.getLocuriLibere()){
                if(!t.inCos(loc,cos)) libere++;
            }
            String mesaj = cursa + " • " + perioada + "\nTribuna " + t + " • " + Math.round(pret(t)*100)/100.0
                    + " € pe bilet\nLocuri libere: " + libere + "\nVezi harta acestei tribune?";
            int raspuns = JOptionPane.showConfirmDialog(panel,mesaj,"Recomandare",JOptionPane.YES_NO_OPTION);
            if(raspuns==JOptionPane.YES_OPTION && t!=tribuna) selecteazaTribuna(t);
        } catch(ExceptieDateInvalide e){
            JOptionPane.showMessageDialog(panel,e.getMessage());
        }
    }

    public void selecteazaTribuna(Tribuna t){
        panel.getTribuna().setSelectedItem(t);
    }

    public void reimprospateaza(){
        afiseazaCurse();
    }

    private void actualizeazaPret(){
        if(buget>0) reimprospateaza();
        else afiseazaLocuri();
    }

    private void afiseazaLocuri(){
        JPanel harta = panel.getHarta();
        harta.removeAll();
        panel.getRecomanda().setEnabled(tribuna!=null);

        panel.getTitlu().setText("Nu sunt locuri disponibile pentru filtrele alese.");
        panel.getDetalii().setText("");
        if(tribuna!=null){
            panel.getTitlu().setText(cursa + "  /  " + tribuna);
            deseneazaHarta();
        }
        total();
        harta.revalidate();
        harta.repaint();
    }

    private void deseneazaHarta(){
        JPanel harta = panel.getHarta();
        harta.setLayout(new GridLayout(tribuna.getRanduri(),tribuna.getColoane(),4,4));
        double pretBilet = pret(tribuna);
        int libere = 0;
        for(Loc loc : tribuna.getLocuri()){
            JButton b = panel.butonLoc(loc.toString());
            b.setBackground(LegendaLocuri.LIBER);
            if(loc.isOcupat() || tribuna.inCos(loc,cos)){
                selectie.remove(loc);
                if(loc.isOcupat()) b.setBackground(LegendaLocuri.OCUPAT);
                else b.setBackground(LegendaLocuri.IN_COS);
                b.setEnabled(false);
            } else {
                libere++;
                if(selectie.contains(loc)) b.setBackground(LegendaLocuri.SELECTAT);
            }
            b.setToolTipText(tribuna + " " + loc + " • " + Math.round(pretBilet*100)/100.0 + " €");
            b.addActionListener(e -> alegeLoc(loc,b));
            harta.add(b);
        }
        panel.getDetalii().setText("Ocupare " + Math.round(tribuna.getGradOcupare()*100) + "%     "
                + libere + " locuri libere     " + Math.round(pretBilet*100)/100.0 + " € / bilet");
    }

    private void alegeLoc(Loc loc,JButton b){
        if(selectie.contains(loc)){
            selectie.remove(loc);
            b.setBackground(LegendaLocuri.LIBER);
        } else {
            selectie.add(loc);
            b.setBackground(LegendaLocuri.SELECTAT);
        }
        total();
    }

    private void total(){
        panel.activeazaAdaugare(!selectie.isEmpty());
        panel.getTotal().setText("");
        if(tribuna!=null)
            panel.getTotal().setText("Locuri selectate: " + selectie.size() + "     Total: "
                    + Math.round(selectie.size()*pret(tribuna)*100)/100.0 + " €");
    }

    public void adaugaInCos(){
        if(tribuna==null) return;
        try {
            ArrayList<Bilet> bilete = new ArrayList<>();
            for(Loc loc : tribuna.getLocuri()){
                if(!selectie.contains(loc)) continue;
                if(loc.isOcupat() || tribuna.inCos(loc,cos))
                    throw new ExceptieLocIndisponibil("Loc indisponibil: " + loc);

                Bilet b;
                if(panel.getWeekend().isSelected())
                    b = new BiletWeekend(cursa,tribuna,loc,date.getClientActual());
                else
                    b = new BiletOZi(cursa,tribuna,loc,date.getClientActual(),tip());
                bilete.add(b);
            }
            cos.adaugaBilet(bilete);
        } catch(ExceptieLocIndisponibil e){
            JOptionPane.showMessageDialog(panel,e.getMessage());
        }
        selectie.clear();
        reimprospateaza();
        cosController.refresh();
    }
}
