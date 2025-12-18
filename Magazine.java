/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tp3;

import java.time.LocalDate;

/**
 *
 * @author azdad
 */
public class Magazine extends Article{
    private String issn;
    private String periodicite; 
    private LocalDate datePublication; 
    
    public Magazine (String description, double prixInitial, int nbreExemplaires, String issn, String periodicite, LocalDate datePublication ){
        super(description, prixInitial, nbreExemplaires);
        this.issn = issn;
        this.periodicite = periodicite;
        this.datePublication = datePublication;
    }
    
    @Override
    public String getNumero() {
        return issn;
    }
    
    @Override
    public String toString(){
        return super.toString() + " - ISNN : " + issn + " - " + periodicite + " - Publié le : " + datePublication;
    }

    @Override
    public double calculerPrix() {
        java.time.LocalDate now = java.time.LocalDate.now();
        long delta = 0;

        if (periodicite.equalsIgnoreCase("hebdomadaire")) {
            delta = datePublication.until(now, java.time.temporal.ChronoUnit.WEEKS);
        } else if (periodicite.equalsIgnoreCase("mensuel")) {
            delta = datePublication.until(now, java.time.temporal.ChronoUnit.MONTHS);
        } else if (periodicite.equalsIgnoreCase("trimestriel")) {
            delta = datePublication.until(now, java.time.temporal.ChronoUnit.MONTHS) / 3;
        }

        if (delta >= 4) return prixInitial * 0.25;
        if (delta >= 2) return prixInitial * 0.50;

        return prixInitial;
    }

    @Override
    public String versFichier() {
        return issn + System.lineSeparator() +
                description + ": " + prixInitial + ": " + nbreExemplaires + ": " + periodicite + ": " + datePublication;
    }
}
