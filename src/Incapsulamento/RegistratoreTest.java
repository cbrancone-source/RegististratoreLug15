package Incapsulamento;

import java.util.Scanner;

public class RegistratoreTest {

	public static void main(String[] args) {
		
		Registratore mioRegistratore = new Registratore();
		Scanner inputNumeri = new Scanner(System.in);
		Scanner inputTesti = new Scanner(System.in);
		
		
		System.out.println("inserire canale su la quale si vuole effetuare la registrazione ");
		mioRegistratore.setCanale(inputNumeri.nextInt());
		
		System.out.println("inserire data nella quale si vuole effetuare la registrazione");
		System.out.println("Rigorosamente nel ordine Giorno, Mese, Anno");
		mioRegistratore.setDataInizio(inputNumeri.nextInt(), inputNumeri.nextInt(), inputNumeri.nextInt());
		
		System.out.println("inserire ora nella quale si vuole effetuare la registrazione");
		System.out.println("Rigorosamente nel ordine Ora, Minuti, Secondi");
		mioRegistratore.setOrarioInizio(inputNumeri.nextInt(), inputNumeri.nextInt(), inputNumeri.nextInt());
		
		System.out.println("inserire durata registrazione desiderata");
		mioRegistratore.setDurata(inputNumeri.nextInt());
		
		
		
		// TODO Auto-generated method stub

	}

}
