package Incapsulamento;

import java.util.Scanner;

public class RegistratoreTest {

	public static void main(String[] args) {
		
		Registratore mioRegistratore = new Registratore();
		Scanner inputNumeri = new Scanner(System.in);
		
		
		System.out.println("inserire canale su la quale si vuole effetuare la registrazione ");
		mioRegistratore.setCanale(inputNumeri.nextInt());
		
		System.out.println("inserire anno nella quale si vuole effetuare la registrazione");
		mioRegistratore.setAnno(inputNumeri.nextInt());
		
		System.out.println("inserire mese nella quale si vuole effetuare la registrazione");
		mioRegistratore.setMese(inputNumeri.nextInt());
		
		System.out.println("inserire giorno nella quale si vuole effetuare la registrazione");
		mioRegistratore.setGiorno(inputNumeri.nextInt());
		
		System.out.println("inserire ora nella quale si vuole effetuare la registrazione");
		mioRegistratore.setOra(inputNumeri.nextInt());
		
		System.out.println("inserire i minuti  nella quale si vuole effetuare la registrazione");
		mioRegistratore.setMinuti(inputNumeri.nextInt());
		
		System.out.println("inserire durata registrazione desiderata");
		mioRegistratore.setDurata(inputNumeri.nextInt());
		
		System.out.println("Registrazione programmata!!!");
		
		
		inputNumeri.close();
		System.exit(0);
		
		
		// TODO Auto-generated method stub

	}

}
