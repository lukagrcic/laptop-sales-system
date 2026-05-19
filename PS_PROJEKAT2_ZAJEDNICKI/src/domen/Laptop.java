/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domen;

import java.io.Serializable;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Luka Grcic
 */
public class Laptop implements Serializable, ApstraktniDomenskiObjekat{
    private int idLaptop;
    private String naziv;
    private double cena;
    private String opis;

    public Laptop() {
    }

    public Laptop(int idLaptop, String naziv, double cena, String opis) {
        this.idLaptop = idLaptop;
        this.naziv = naziv;
        this.cena = cena;
        this.opis = opis;
    }

    public int getIdLaptop() {
        return idLaptop;
    }

    public void setIdLaptop(int idLaptop) {
        this.idLaptop = idLaptop;
    }

    public String getNaziv() {
        return naziv;
    }

    public void setNaziv(String naziv) {
        this.naziv = naziv;
    }

    public double getCena() {
        return cena;
    }

    public void setCena(double cena) {
        this.cena = cena;
    }

    public String getOpis() {
        return opis;
    }

    public void setOpis(String opis) {
        this.opis = opis;
    }

    @Override
    public String toString() {
        return naziv + " " + opis;
    }

    @Override
    public String vratiNazivTabele() {
        return "laptop";
    }

    @Override
    public List<ApstraktniDomenskiObjekat> vratiListu(ResultSet rs) throws Exception {
        List<ApstraktniDomenskiObjekat> lista = new ArrayList<>();
        while(rs.next()){
            int idLaptop = rs.getInt("laptop.idLaptop");
            String naziv = rs.getString("laptop.naziv");
            double cena = rs.getDouble("laptop.cena");
            String opis = rs.getString("laptop.opis");
            Laptop l = new Laptop(idLaptop, naziv, cena, opis);
            lista.add(l);
        }
        return lista;
    }

    @Override
    public String vratiKoloneZaUbacivanje() {
        return "naziv,cena,opis";
    }

    @Override
    public String vratiVrednostiZaUbacivanje() {
        return "'"+naziv+"',"+cena+",'"+opis+"'";
    }

    @Override
    public String vratiPrimarniKljuc() {
        return "laptop.idLaptop="+idLaptop;
    }

    @Override
    public ApstraktniDomenskiObjekat vratiObjekatIzRS(ResultSet rs) throws Exception {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public String vratiVrednostZaIzmenu() {
        String safeOpis = opis.replace("'", "''");
        return "naziv='"+naziv+"',cena="+cena+",opis='"+safeOpis+"'";
    }
    
    
}
