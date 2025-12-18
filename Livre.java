/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tp3;

/**
 *
 * @author azdad
 */
public class Livre extends Article{
    protected String isbn;
    protected int nbPages;


    public Livre (String description, double prixInitial, int nbreExemplaires, String isbn, int nbPages){
        super(description, prixInitial, nbreExemplaires);
        this.isbn = isbn;
        this.nbPages = nbPages;
    }

    @Override
    public String getNumero() {
        return isbn;
    }
    
    @Override
    public String toString(){
        return super.toString() + " - ISBN : " + isbn + " - " + nbPages + " pages";
    }


    @Override
    public double calculerPrix() {
        if (java.time.LocalDate.now().getMonthValue() == 4) {
            return prixInitial * 0.5;
        }
        return prixInitial;
    }

    @Override
    public String versFichier() {
        return isbn + System.lineSeparator() +
                description + ": " + prixInitial + ": " + nbreExemplaires + ": " + nbPages;
    }
}