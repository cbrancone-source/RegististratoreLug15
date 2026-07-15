package Incapsulamento;

import java.util.Scanner;

public class Registratore {
	private int canale;
	private int giorno;
	private int mese;
	private int anno;
	private int ora;
	private int minuti;
	private int secondi;
	private int durata;
	
	Scanner inputNumeri = new Scanner(System.in);
	Scanner inputTesti = new Scanner(System.in);
	
	public void setCanale(int canale) {
		boolean ancora = true;
		
		do {
			if(canale > 0 && canale < 1000) {
				this.canale = canale;
				ancora = false;
			}else {
				System.out.println("--- Canale inserito non valido----");
				canale = inputNumeri.nextInt();
			}
		}while(ancora);
	}
	public int getCanale() {
		return canale;
	}
	private int setGiorniNelMese(int mese) {
	    switch (mese) {
	        case 4: case 6: case 9: case 11:
	            return 30;
	        case 2:
	            return 28;
	        default:
	            return 31;
	    }
	}
	public int getGiorniNelMese() {
		return mese;
	}
	public void setDataInizio(int giorno, int mese, int anno) {
	    boolean ancora = true;
	    
	    do {
	     
	        if (anno >= 2026 && (mese >= 1 && mese <= 12) && (giorno >= 1 && giorno <= setGiorniNelMese(mese))) {
	            this.anno = anno;
	            this.mese = mese;
	            this.giorno = giorno;
	            ancora = false; 
	        } else {
	            System.out.println("--- Data inserita non valida o inesistente! Riprova ---");
	            System.out.print("Reinserisci il giorno: ");
	            giorno = inputNumeri.nextInt();
	            System.out.print("Reinserisci il mese: ");
	            mese = inputNumeri.nextInt();
	            System.out.print("Reinserisci l'anno: ");
	            anno = inputNumeri.nextInt();
	        }
	    } while(ancora);
	}
	
	public int getGiorno() {
	    return giorno;
	}
	public int getAnno() {
	    return anno;
	}
	public void setOrarioInizio(int ora, int minuti, int secondi) {
	    boolean ancora = true;
	    
	    do {
	       
	        if ((ora >= 0 && ora <= 23) && (minuti >= 0 && minuti <= 59) && (secondi >= 0 && secondi <= 59)) {
	            this.ora = ora;
	            this.minuti = minuti;
	            this.secondi = secondi;
	            ancora = false;
	        } else {
	            System.out.println("--- Orario inserito non valido riprova ---");
	            System.out.print("Reinserisci l'ora tra 0 e le 23: ");
	            ora = inputNumeri.nextInt();
	            System.out.print("Reinserisci i minuti tra i 0 ei 59: ");
	            minuti = inputNumeri.nextInt();
	            System.out.print("Reinserisci i secondi tra 0 ei 59: ");
	            secondi = inputNumeri.nextInt();
	        }
	    } while(ancora);
	}


	public int getOra() {
		return ora;
	}
	
	public int getMinuti() {
		return minuti;
	}
	
	public int getSecondi() {
		return secondi;
	}
	

	public void setDurata(int durata) {
	    boolean ancora = true;
	    
	    do {
	        if (durata > 0) {
	            this.durata = durata;
	            ancora = false;
	        } else {
	            System.out.println("--- La durata deve essere maggiore di 0 minuti riprova ---");
	            durata = inputNumeri.nextInt();
	        }
	    } while(ancora);
	}
	public int getDurata() {
		return durata;
	}

}
