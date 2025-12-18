/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tp3;

/**
 *
 * @author azdad
 */
public abstract class Article {
    protected String description;
    protected double prixInitial;
    protected int nbreExemplaires;

    public Article(String description, double prixInitial, int nbreExemplaires) {
        this.description = description;
        this.prixInitial = prixInitial;
        this.nbreExemplaires = nbreExemplaires;
    }

    public abstract String getNumero();

    public boolean placerApres(Article autre){
        return this.getNumero().compareTo(autre.getNumero())>0;
    }

    public void ajouter(int qte){
        this.nbreExemplaires += qte;
    }

    public void retirer(int qte){
        if(this.nbreExemplaires >= qte) {
            this.nbreExemplaires -= qte;
        }
    }

    public abstract double calculerPrix();

    @Override
    public String toString(){
        return description + " - Prix : " + prixInitial + "$ - Stock : " + nbreExemplaires;
    }

    public abstract String versFichier();


}
