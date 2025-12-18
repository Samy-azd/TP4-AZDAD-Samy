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
public class BonDepot {
    private static int compteur = 1;
    
    private int numeroBon;
    private String telephone;
    private LocalDate dateDepot; // 
    private LigneDepot[] lignes; // 
    private int nbLignes;

    public BonDepot(String telephone, int maxArticles) {
        this.numeroBon = compteur ++;
        this.telephone = telephone;
        this.dateDepot = LocalDate.now();
        this.lignes = new LigneDepot[maxArticles];
        this.nbLignes = 0;
    }

    public String versFichier() {
        String s = numeroBon + System.lineSeparator();
        s += telephone + ": " + dateDepot + ": " + nbLignes;
        for (int i = 0; i < nbLignes; i++) {
            s += System.lineSeparator() + lignes[i].versFichier();
        }
        return s;
    }

    public void ajouterLigne(String numero, int quantite) {
        if (nbLignes < lignes.length) {
            lignes[nbLignes++] = new LigneDepot(numero, quantite);
        }
    }
}
