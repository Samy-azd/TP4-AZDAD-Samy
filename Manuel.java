/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tp3;

/**
 *
 * @author azdad
 */
public class Manuel extends Livre {
    private String matiere;
    private String niveau;
    
    public Manuel(String description , double prixInitial, int nbreExemplaires, String isbn, int nbPages, String matiere, String niveau){
        super(description, prixInitial,nbreExemplaires , isbn, nbPages); 
        this.matiere = matiere;
        this.niveau = niveau;
    }
    
    @Override
    public String toString(){
        return super.toString() + " - Matiere : " + matiere + " - Niveau : " + niveau;
    }

    @Override
    public String versFichier() {
        return isbn + System.lineSeparator() +
                description + ": " + prixInitial + ": " + nbreExemplaires + ": " + nbPages + ": " + matiere + ": " + niveau;
    }
}




