package controller;

import model.*;
import view.CursePanel;
import view.Tema;
import view.RecomandareDialog;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;
import java.util.HashSet;

public class CurseController {
    private DataStore date;
    private CursePanel panel;
    private Tribuna anterioara;
    private HashSet<Loc> selectie = new HashSet<>();
    private Color liber, ocupat, selectat;
    private boolean actualizare;
    private double maxim = Double.POSITIVE_INFINITY;
    private String tip() {
        return panel.getWeekend().isSelected() ? "Weekend" : Tarife.ZILE[panel.getZile().getSelectedIndex()];
    }

    private double pret(Tribuna t) {
        return Tarife.pret(t, tip());
    }

    public ArrayList<Bilet> bileteSelectate() {
        ArrayList<Bilet> lista = new ArrayList<>();
        Tribuna t = (Tribuna) panel.getTribuna().getSelectedItem();
        if (t == null) return lista;
        for (Loc loc : t.getLocuri()) {
            if (!selectie.contains(loc)) continue;
            Client client = date.getClientActual();
            if (panel.getWeekend().isSelected())
                lista.add(new BiletWeekend(cursaSelectata(), t, loc, client));
            else
                lista.add(new BiletOZi(cursaSelectata(), t, loc, client, tip()));
        }
        return lista;
    }

    public void reimprospateaza() {
        if (anterioara != null) {
            selectie.retainAll(anterioara.getLocuriLibere());
        }
        afiseazaCurse();
    }

    public void recomanda() {

        Tribuna initiala = (Tribuna) panel.getTribuna().getSelectedItem();
        if (initiala == null) return;
        if (!aplicaBuget() || cursaSelectata() == null) {
            JOptionPane.showMessageDialog(panel, panel.getMesaj().getText());
            return;
        }
        int limita = 1;
        for (Tribuna t : cursaSelectata().getTribune().values()) {
            if (t.getColoane() > limita) limita = t.getColoane();
        }
        RecomandareDialog dialog = new RecomandareDialog(panel, cursaSelectata().getNume(),
                initiala.getNume(), limita, selectie.size());
        dialog.laSchimbare(e -> arataOferta(dialog, initiala));
        dialog.getConfirma().addActionListener(e -> confirmaOferta(dialog, initiala));
        arataOferta(dialog, initiala);
        dialog.setVisible(true);
    }

    private boolean respectaPreferinta(Tribuna t, String criteriu) {
        if (criteriu.equals("Vedere la start")) return t.isZonaStart();
        if (criteriu.equals("Depășiri")) return t.isZonaDepasiri();
        if (criteriu.equals("Tribună acoperită")) return t.isZonaAcoperita();
        return true;
    }

    private Tribuna recomandare(RecomandareDialog dialog, Tribuna initiala) {
        Tribuna alegere = null;
        for (Tribuna t : cursaSelectata().getTribune().values()) {
            if (dialog.isDoarAici() && t != initiala) continue;
            if (!respectaPreferinta(t, dialog.getCriteriu())) continue;
            if (pret(t) > maxim) continue;
            if (RecomandareLocuri.cauta(t, dialog.getNumar()).isEmpty()) continue;
            if (alegere == null || pret(t) < pret(alegere)) alegere = t;
        }
        return alegere;
    }

    private void arataOferta(RecomandareDialog dialog, Tribuna initiala) {
        Tribuna t = recomandare(dialog, initiala);
        int n = dialog.getNumar();
        if (t == null) {
            String cerere = n == 1 ? "un loc liber" : n + " locuri libere alăturate";
            dialog.afiseaza("<html>Nu am găsit " + cerere + " pentru aceste criterii.<br>"
                    + "Schimbă preferința, numărul de bilete sau bugetul.</html>", false);
            return;
        }
        String nume = "";
        for (Loc loc : RecomandareLocuri.cauta(t, n)) {
            if (!nume.isEmpty()) nume += ", ";
            nume += loc;
        }
        String mesaj = "Rămâi în tribuna " + t + ".";
        if (t != initiala) mesaj = "Vei schimba tribuna din " + initiala + " în " + t + ".";
        dialog.afiseaza(String.format("<html><b style='font-size:15pt'>%s · %s</b><br>"
                + "%d × %.2f € &nbsp; · &nbsp; <b>Total %.2f €</b><br><br>"
                + "<b style='color:#ffd065'>%s</b><br>Fiecare tribună are propria hartă și locuri separate."
                + "<br>Confirmarea înlocuiește selecția de pe hartă.</html>",
                t.getNume(), nume, n, pret(t), n * pret(t), mesaj), true);
    }

    private void confirmaOferta(RecomandareDialog dialog, Tribuna initiala) {
        Tribuna t = recomandare(dialog, initiala);
        if (t == null) {
            arataOferta(dialog, initiala);
            return;
        }
        selecteazaTribuna(t);
        selectie.clear();
        selectie.addAll(RecomandareLocuri.cauta(t, dialog.getNumar()));
        redeseneaza();
        String traseu = t.getNume();
        if (initiala != t) traseu = initiala + " → " + t;
        String numar = selectie.size() == 1 ? "1 loc selectat" : selectie.size() + " locuri selectate";
        panel.getMesaj().setText("Recomandare • " + traseu + "   ·   " + numar);
        dialog.dispose();
    }

    private boolean eligibila(Tribuna t) {
        return pret(t) <= maxim && !t.getLocuriLibere().isEmpty();
    }

    private boolean aplicaBuget() {
        String text = panel.getBuget().getText().trim().replace(',', '.');
        if (!text.isEmpty() && !text.matches("[0-9]{1,8}([.][0-9]{1,2})?")) {
            panel.getMesaj().setText("Introdu o sumă pozitivă, de exemplu 100,50.");
            return false;
        }
        maxim = text.isEmpty() ? Double.POSITIVE_INFINITY : Double.parseDouble(text);
        afiseazaCurse();
        return true;
    }

    public CurseController(DataStore date, CursePanel panel, Color liber, Color ocupat, Color selectat) {
        this.date = date;
        this.panel = panel;
        this.liber = liber;
        this.ocupat = ocupat;
        this.selectat = selectat;
        panel.getRecomanda().addActionListener(e -> recomanda());
        panel.getTara().addItem("Toate");
        ArrayList<String> tari = new ArrayList<>();
        for (Cursa c : date.getCurse()) {
            if (!tari.contains(c.getTara())) {
                tari.add(c.getTara());
                panel.getTara().addItem(c.getTara());
            }
        }
        panel.getTara().addActionListener(e -> afiseazaCurse());
        panel.getSortare().addActionListener(e -> {
            date.sorteazaCurse();
            afiseazaCurse();
        });
        panel.getTabel().getSelectionModel().addListSelectionListener(e -> {
            if (!actualizare && !e.getValueIsAdjusting()) afiseazaTribune();
        });
        panel.getTribuna().addActionListener(e -> {
            if (!actualizare) redeseneaza();
        });
        panel.getWeekend().addItemListener(e -> {
            panel.getZile().setEnabled(!panel.getWeekend().isSelected());
            afiseazaCurse();
        });
        panel.getZile().addActionListener(e -> afiseazaCurse());
        panel.getAplica().addActionListener(e -> aplicaBuget());
        panel.getBuget().addActionListener(e -> aplicaBuget());
        panel.getReset().addActionListener(e -> {
            panel.getBuget().setText("");
            maxim = Double.POSITIVE_INFINITY;
            panel.getTara().setSelectedIndex(0);
        });
        afiseazaCurse();
    }

    private Cursa cursaSelectata() {
        int rand = panel.getTabel().getSelectedRow();
        return rand < 0 ? null : (Cursa) panel.getTabel().getValueAt(rand, 0);
    }

    private void afiseazaCurse() {
        Cursa veche = cursaSelectata();
        actualizare = true;
        String tara = (String) panel.getTara().getSelectedItem();
        ArrayList<Cursa> lista = date.getCurse();
        if (!"Toate".equals(tara)) lista = date.cautaCurse(tara);
        ArrayList<Cursa> curse = new ArrayList<>();
        for (Cursa c : lista) {
            for (Tribuna t : c.getTribune().values()) {
                if (eligibila(t)) {
                    curse.add(c);
                    break;
                }
            }
        }
        DefaultTableModel tabel = (DefaultTableModel) panel.getTabel().getModel();
        tabel.setRowCount(0);
        DateTimeFormatter format = DateTimeFormatter.ofPattern("dd MMM yyyy", Locale.forLanguageTag("ro"));
        for (Cursa c : curse) tabel.addRow(new Object[]{c, c.getTara(), c.getData().format(format)});
        int index = Math.max(0, curse.indexOf(veche));
        if (!curse.isEmpty()) panel.getTabel().setRowSelectionInterval(index, index);
        panel.getMesaj().setText(curse.isEmpty() ? "Nicio tribună disponibilă. Încearcă alt buget sau altă zi."
                : curse.size() + " curse disponibile" + (Double.isFinite(maxim) ? String.format("   •   Maxim %.2f € / bilet", maxim) : ""));
        actualizare = false;
        afiseazaTribune();
    }

    private void afiseazaTribune() {
        actualizare = true;
        panel.getTribuna().removeAllItems();
        Cursa c = cursaSelectata();
        panel.getTitlu().setText(c == null ? "Alege o cursă" : c.getNume());
        if (c != null) {
            for (Tribuna t : c.getTribune().values()) {
                if (eligibila(t)) {
                    panel.getTribuna().addItem(t);
                    if (t == anterioara) panel.getTribuna().setSelectedItem(t);
                }
            }
        }
        actualizare = false;
        redeseneaza();
    }

    public void selecteazaTribuna(Tribuna t) {
        panel.getTribuna().setSelectedItem(t);
    }

    private void redeseneaza() {

        JPanel harta = panel.getHarta();
        harta.removeAll();
        Tribuna t = (Tribuna) panel.getTribuna().getSelectedItem();
        if (anterioara != t) selectie.clear();
        if (panel.getMesaj().getText().startsWith("Recomandare")) panel.getMesaj().setText(" ");
        if (t != null) panel.getTitlu().setText("<html>" + cursaSelectata().getNume()
                + " &nbsp; / &nbsp; <font color='#FFD065'>" + t.getNume() + "</font></html>");
        anterioara = t;
        panel.getRecomanda().setEnabled(t != null);
        panel.getAdauga().setEnabled(false);
        panel.getDetalii().setText("");
        panel.getTotal().setText("");
        if (t != null) {
            harta.setLayout(new GridLayout(t.getRanduri(), t.getColoane(), 5, 5));
            for (Loc loc : t.getLocuri()) {
                JButton buton = Tema.buton(loc.toString());
                actualizeazaLoc(buton, t, loc);
                buton.addActionListener(e -> {
                    if (panel.getMesaj().getText().startsWith("Recomandare")) panel.getMesaj().setText(" ");
                    if (selectie.contains(loc)) selectie.remove(loc);
                    else selectie.add(loc);
                    actualizeazaLoc(buton, t, loc);
                    detalii(t);
                });
                harta.add(buton);
            }
            detalii(t);
        }
        harta.revalidate();
        harta.repaint();
    }

    private void actualizeazaLoc(JButton buton, Tribuna t, Loc loc) {
        String stare = "Liber";
        buton.setEnabled(!loc.isOcupat());
        buton.setForeground(Color.BLACK);
        buton.setBackground(liber);
        if (loc.isOcupat()) {
            stare = "Ocupat";
            buton.setForeground(new Color(0xFFC1C6));
            buton.setBackground(ocupat);
        } else if (selectie.contains(loc)) {
            stare = "Selectat";
            buton.setBackground(selectat);
        }
        buton.setToolTipText(String.format("%s · %s • %s • %.2f €", t, loc, stare, pret(t)));
    }

    private void detalii(Tribuna t) {
        panel.getAdauga().setEnabled(!selectie.isEmpty());
        panel.getDetalii().setText(String.format("Ocupare %.0f%%   •   %d locuri libere   •   %.2f € / bilet",
                t.getGradOcupare() * 100, t.getLocuriLibere().size(), pret(t)));
        panel.getTotal().setText(String.format("Total estimat   %.2f €    ·    Selectate %d",
                selectie.size() * pret(t), selectie.size()));
    }
}
