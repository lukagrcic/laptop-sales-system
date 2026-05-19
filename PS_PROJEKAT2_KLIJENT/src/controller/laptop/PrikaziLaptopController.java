/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller.laptop;

import domen.Laptop;
import forme.laptop.PrikaziLaptopForma;
import forme.model.ModelTabeleLaptop;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import javax.swing.JOptionPane;

/**
 *
 * @author Luka Grcic
 */
public class PrikaziLaptopController {
    private final PrikaziLaptopForma plf;

    public PrikaziLaptopController(PrikaziLaptopForma plf) {
        this.plf = plf;
        addActionListeners();
    }

    private void addActionListeners() {
        plf.addBtnObrisiActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int red = plf.getjTableLaptopovi().getSelectedRow();
                if(red==-1){
                    System.out.println("Niste selektovani laptop");
                    JOptionPane.showMessageDialog(plf, "Sistem ne moze da obrise laptop", "Greska", JOptionPane.WARNING_MESSAGE);
                }else{
                    ModelTabeleLaptop mtl = (ModelTabeleLaptop) plf.getjTableLaptopovi().getModel();
                    Laptop l = mtl.getLista().get(red);
                    try{
                        komunikacija.Komunikacija.getInstance().obrisiLaptop(l);
                        JOptionPane.showMessageDialog(plf, "Sistem je obrisao laptop", "Uspesno", JOptionPane.INFORMATION_MESSAGE);
                        pripremiFormu();
                    }catch(Exception ex){
                        JOptionPane.showMessageDialog(plf, "Sistem ne moze da obrise laptop", "Greska", JOptionPane.WARNING_MESSAGE);
                    }
                    
                }
            }
        });
        
        plf.addBtnIzmeniActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int red = plf.getjTableLaptopovi().getSelectedRow();
                if(red==-1){
                    System.out.println("Niste selektovali laptop");
                    JOptionPane.showMessageDialog(plf, "Sistem ne moze da nadje laptop", "Greska", JOptionPane.WARNING_MESSAGE);
                }else{
                    ModelTabeleLaptop mtl = (ModelTabeleLaptop) plf.getjTableLaptopovi().getModel();
                    Laptop l = mtl.getLista().get(red);
                    JOptionPane.showMessageDialog(plf, "Sistem je nasao laptop", "Uspesno", JOptionPane.INFORMATION_MESSAGE);
                    cordinator.Cordinator.getInstance().dodajParam("laptop", l);
                    cordinator.Cordinator.getInstance().otvoriAzurirajLaptopFormu();
                }
            }
        });
        
        
        plf.addBtnPretraziActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String naziv = plf.getjTextFieldNaziv().getText().trim().toLowerCase();
                
                try{
                    List<Laptop> laptopovi = komunikacija.Komunikacija.getInstance().ucitajLaptopove(naziv);
                    if(laptopovi.size()>0){
                        JOptionPane.showMessageDialog(plf, "Sistem je pronasao laptopove po zadatim kriterijumima", "Uspesno", JOptionPane.INFORMATION_MESSAGE);
                        ModelTabeleLaptop mtl = new ModelTabeleLaptop(laptopovi);
                        plf.getjTableLaptopovi().setModel(mtl);
                    }
                    else{
                        JOptionPane.showMessageDialog(plf, "Sistem ne moze da pronadje laptopove po zadatim kriterijumima", "Greska", JOptionPane.WARNING_MESSAGE);
                    }
                }catch(Exception ex){
                    JOptionPane.showMessageDialog(plf, "Sistem ne moze da pronadje laptopove po zadatim kriterijumima", "Greska", JOptionPane.WARNING_MESSAGE);
                }
            }
        });
        
        plf.addBtnRefreshActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                osveziFormu();
            }
        });
        
        
        plf.getjTableLaptopovi().addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                int row = plf.getjTableLaptopovi().rowAtPoint(evt.getPoint());
                int col = plf.getjTableLaptopovi().columnAtPoint(evt.getPoint());

                // Proveri da li je kliknuto na validno polje
                if (row >= 0 && col >= 0) {
                    Object vrednost = plf.getjTableLaptopovi().getValueAt(row, col);

                    // Ako želiš da reaguješ samo na određenu kolonu, recimo kolona 2:
                    if (col == 3) {
                        JOptionPane.showMessageDialog(
                                null,
                                vrednost,
                                "Opis Laptopa",
                                JOptionPane.INFORMATION_MESSAGE
                        );
                    }
                }
            }
        });
    }
    
    public void otvoriFormu(){
        pripremiFormu();
        plf.setVisible(true);
    }

    private void pripremiFormu() {
        List<Laptop> laptopovi = komunikacija.Komunikacija.getInstance().ucitajLaptopove();
        ModelTabeleLaptop mtl = new ModelTabeleLaptop(laptopovi);
        plf.getjTableLaptopovi().setModel(mtl);
    }

    public void osveziFormu() {
        pripremiFormu();
    }
    
}
