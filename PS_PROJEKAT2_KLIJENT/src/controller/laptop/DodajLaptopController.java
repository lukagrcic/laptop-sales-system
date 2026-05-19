/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller.laptop;

import domen.Laptop;
import forme.laptop.DodajLaptopForma;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;
import komunikacija.Komunikacija;

/**
 *
 * @author Luka Grcic
 */
public class DodajLaptopController {
    private final DodajLaptopForma dlf;

    public DodajLaptopController(DodajLaptopForma dlf) {
        this.dlf = dlf;
        addActionListener();
    }

    private void addActionListener() {
        dlf.dodajAddActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String naziv = dlf.getjTextFieldNaziv().getText().trim();
                double cena;
                try {
                    cena = Double.parseDouble(dlf.getjTextFieldCena().getText().trim());
                } catch (NumberFormatException ex) {
                    System.out.println("Greska, cena mora da bude broj");
                    JOptionPane.showMessageDialog(dlf, "Sistem ne moze da doda laptop", "Greska", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                
                String opis = dlf.getjTextAreaOpis().getText().trim();
                
                Laptop l = new Laptop(-1,naziv,cena,opis);
                
                try{
                    Komunikacija.getInstance().dodajLaptop(l);
                    JOptionPane.showMessageDialog(dlf, "Sistem je dodao laptop", "Uspesno", JOptionPane.INFORMATION_MESSAGE);
                    
                    dlf.dispose();
                }catch(Exception ex){
                    ex.printStackTrace();
                    JOptionPane.showMessageDialog(dlf, "Sistem ne moze da doda laptop", "Greska", JOptionPane.WARNING_MESSAGE);
                }
            }
        });
    }
    
    public void otvoriFormu(){
        dlf.setVisible(true);
    }
}
