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
public class ObrisiLaptopSO extends ApstraktnaGenerickaOperacija {

    @Override
    protected void preduslovi(Object objekat) throws Exception {
        if(objekat==null || !(objekat instanceof Laptop)){
            throw new Exception("Sistem ne moze da nadje Laptop po zadatim kriterijumima");
        }
    }

    @Override
    protected void izvrsiOperaciju(Object objekat, String kljuc) throws Exception {
        broker.delete((Laptop)objekat);
    }
    
}
