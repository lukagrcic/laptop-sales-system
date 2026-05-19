/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacije.laptop;

import domen.Laptop;
import operacije.ApstraktnaGenerickaOperacija;

/**
 *
 * @author Luka Grcic
 */
public class AzurirajLaptopSO extends ApstraktnaGenerickaOperacija {

    @Override
    protected void preduslovi(Object objekat) throws Exception {
        if(objekat==null || !(objekat instanceof Laptop)){
            throw new Exception("Sistem ne moze da nadje laptop po zadatim kriterijumima");
        }
        Laptop l = (Laptop) objekat;
        if(l.getNaziv()==null || l.getNaziv().isEmpty()){
            throw new Exception("Naziv ne sme biti prazan");
        }
        if(l.getCena()<=0){
            throw new Exception("Cena mora biti veca od 0");
        }
        if(l.getOpis()==null || l.getOpis().isEmpty()){
            throw new Exception("Opis ne sme biti prazan");
        }
    }

    @Override
    protected void izvrsiOperaciju(Object objekat, String kljuc) throws Exception {
        broker.edit((Laptop)objekat);
    }
    
}
