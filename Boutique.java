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
public class Boutique {
    
    public static void main(String[] args){
        
        Livre l = new Livre ("Mon livre 2025", 15, 10, "9782707356841",456 );
        System.out.println(l.getNumero());
        System.out.println(l.toString());
        
        Manuel m = new Manuel ("Mon livre 2025", 15, 50, "9782707356755",456, "Java", "Annee 2" );
        System.out.println(m.getNumero());
        System.out.println(m.toString());
        
        Magazine mag = new Magazine ("Mon magazine 2025", 3, 40, "056785688","mensuel", LocalDate.parse("2025-11-28") );
        System.out.println(mag.getNumero());
        System.out.println(mag.toString());
        
        

        
        
        
        
        
    }
    
}
