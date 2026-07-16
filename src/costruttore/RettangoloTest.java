package costruttore;

import java.util.Scanner;

public class RettangoloTest {
    public static void main(String[] args) {
       
        Scanner input = new Scanner(System.in);
        
        System.out.println("configurazione rettangolo 1");
        System.out.print("Inserisci la base del primo rettangolo: ");
        int base1 = input.nextInt(); 
        System.out.print("Inserisci l'altezza del primo rettangolo: ");
        int altezza1 = input.nextInt();

       
        Rettangolo rettangolo1 = new Rettangolo();
        rettangolo1.impostaDimensioni(base1, altezza1);
        
        System.out.println("\n-> Risultato Rettangolo 1:");
        System.out.println("Area: " + rettangolo1.calcolaArea());
        System.out.println("Disegno:");
        rettangolo1.disegna();
        
        System.out.println("");
        System.out.println("");

        System.out.println("configurazione rettangolo 2");
        System.out.print("Inserisci la base del secondo rettangolo: ");
        int base2 = input.nextInt();
        
        System.out.print("Inserisci l'altezza del secondo rettangolo: ");
        int altezza2 = input.nextInt();

       
        Rettangolo rettangolo2 = new Rettangolo(base2, altezza2);
        
        System.out.println(" Risultato Rettangolo 2:");
        System.out.println("Area: " + rettangolo2.calcolaArea());
        System.out.println("Disegno:");
        rettangolo2.disegna();

       
        input.close();
    }
}