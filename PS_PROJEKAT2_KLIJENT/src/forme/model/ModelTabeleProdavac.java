/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package forme.model;

import domen.Prodavac;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author Luka Grcic
 */
public class ModelTabeleProdavac extends AbstractTableModel{
    
    List<Prodavac> lista = new ArrayList<>();
    String[] kolone = {"id", "ime", "prezime", "korisnicko ime"};

    public ModelTabeleProdavac() {
    }

    public ModelTabeleProdavac(List<Prodavac> lista) {
        this.lista = lista;
    }
    
    

    @Override
    public int getRowCount() {
        return lista.size();
    }

    @Override
    public int getColumnCount() {
        return kolone.length;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Prodavac p = lista.get(rowIndex);
        
        switch (columnIndex) {
            case 0:
                return p.getIdProdavac();
            case 1:
                return p.getIme();
            case 2:
                return p.getPrezime();
            case 3:
                return p.getKorisnickoIme();
            default:
                return "N/A";
        }
        
    }

    @Override
    public String getColumnName(int column) {
        return kolone[column];
    }

    public List<Prodavac> getLista() {
        return lista;
    }
    
    
    
}
