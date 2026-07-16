package Incapsulamento;

import java.util.Scanner;

public class Registratore {
    private int canale;
    private int giorno;
    private int mese;
    private int anno;
    private int ora;
    private int minuti;
    private int durata;
    
   
    private Scanner inputNumeri = new Scanner(System.in);
    
    public void setCanale(int canale) {
        boolean ancora = true;
        do {
            if(canale > 0 && canale < 1000) {
                this.canale = canale;
                ancora = false;
            } else {
                System.out.println("--- Canale inserito non valido (deve essere tra 1 e 999) ----");
                System.out.print("Reinserisci il canale: ");
                canale = inputNumeri.nextInt();
            }
        } while(ancora);
    }

    public int getCanale() {
        return canale;
    }

   
    private int calcolaGiorniNelMese(int mese, int anno) {
        switch (mese) {
            case 4: case 6: case 9: case 11:
                return 30;
            case 2:
                return 28;
            default:
                return 31;
        }
    }
    
    public void setAnno(int anno) {
        boolean ancora = true;
        do {
            if (anno >= 2026) {
                this.anno = anno;
                ancora = false;
            } else {
                System.out.println("Anno inserito non valido o passato rienserire:");
                anno = inputNumeri.nextInt();
            }
        } while(ancora);
    }

    public int getAnno() {
        return anno;
    }

    public void setMese(int mese) {
        boolean ancora = true;
        do {
            if (mese >= 1 && mese <= 12) {
                this.mese = mese;
                ancora = false; 
            } else {
                System.out.println("Mese inserito non valido reinserirlo: ");
                mese = inputNumeri.nextInt();
            }
        } while(ancora); 
    }
        
    public int getMese() {
        return mese;
    }

    public void setGiorno(int giorno) {
        boolean ancora = true;
        do {
           
            int giorniMassimi = calcolaGiorniNelMese(this.mese, this.anno);
            if(giorno >= 1 && giorno <= giorniMassimi) {
                this.giorno = giorno;
                ancora = false; 
            } else {
                System.out.println("Giorno non valido per il mese/anno selezionati");
                System.out.print("Reinserisci il giorno questo me ha: " + giorniMassimi+" giorni" );
                giorno = inputNumeri.nextInt();
            }
        } while(ancora);
    }

    public int getGiorno() {
        return giorno;
    }
    

    public void  setOra(int ora) {
    	boolean ancora = true;
    	do {
    		if(ora >= 0 && ora <= 23) {
    			this.ora = ora;
    			ancora = false; 
    		}else {
    			System.out.print("Ora inserita non valida reinserila: ");
                ora = inputNumeri.nextInt();
    			
    		}
    	}while(ancora);
    }

    public int getOra() {
        return ora;
    }
    
    public void setMinuti(int minuti) {
    	boolean ancora= true;
    	do {
    		if(minuti >= 0 && minuti <= 59) {
    			this.minuti = minuti;
    			ancora = false; 
    			
    			
    		}else {
    			System.out.print("Minuti inseriti non validi reinserirli: ");
                minuti = inputNumeri.nextInt();
    		}
    	}while(ancora);
    }
    public int getMinuti() {
        return minuti;
    }


    public void setDurata(int durata) {
        boolean ancora = true;
        do {
            if (durata > 0) { 
                this.durata = durata;
                ancora = false;
            }else {
                System.out.println(" La durata deve essere maggiore di 0 minuti");
                System.out.print("Reinserisci la durata desiderata : ");
                durata = inputNumeri.nextInt();
            }
        } while(ancora);
    }

    public int getDurata() {
        return durata;
    }
    
    

}
