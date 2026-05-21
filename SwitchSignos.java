package SwitchCase;

import java.util.Scanner;

public class SwitchSignos {
	public static void main(String[] args) {
		int dia, mes;

		Scanner ler = new Scanner(System.in);
		System.out.println("Insira Seu dia de nascimento: ");
		dia = ler.nextInt();

		System.out.println("Insira seu mês de nascimento: (1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12.)");
		mes = ler.nextInt();
		ler.close();

		switch (mes) {
		case 1:
			if (dia <= 19) {
				System.out.println("Seu signo é: Capricórnio.");
			}
			if (dia >= 20) {
				System.out.println("Seu signo é: Aquário.");
			}
			break;

		case 2:
			if (dia <= 18) {
				System.out.println("Seu signo é: Aquário.");
			}
			if (dia >= 19) {
				System.out.println("Seu signo é: Peixes.");
			}

			break;
		case 3:
			if (dia <= 20) {
				System.out.println("Seu signo é: Peixes.");
			}
			if (dia >= 21) {
				System.out.println("Seu signo é: Áries.");
			}
			break;
		case 4:
			if (dia <= 19) {
				System.out.println("Seu signo é de: Áries.");
			}
			if (dia >= 20) {
				System.out.println("Seu signo é de: Touro.");
			}

			break;
		case 5:
			if (dia <= 20) {
				System.out.println("Seu signo é de: Touro.");
			}
			if (dia >= 21) {
				System.out.println("Seu signo é de: Gêmeos.");
			}
			break;
		case 6:
			if (dia <= 20) {
				System.out.println("Seu signo é de: Gêmeos.");
			}
			if (dia >= 21) {
				System.out.println("Seu signo é de: Câncer.");
			}
			break;
		case 7:
			if (dia <= 22) {
				System.out.println("Seu signo é de: Câncer.");
			}
			if (dia >= 23) {
				System.out.println("Seu signo é de: Leão.");
			}
			break;
		case 8:
			if (dia <= 22) {
				System.out.println("Seu signo é de: Leão.");
			}
			if (dia >= 23) {
				System.out.println("Seu signo é de: Virgem.");
			}
			break;
		case 9:
			if (dia <= 22) {
				System.out.println("Seu signo é de: Virgem.");
			}
			if (dia >= 23) {
				System.out.println("Seu signo é de: Libra.");
			}
			break;
		case 10:
			if (dia <= 22) {
				System.out.println("Seu signo é de: Libra.");
			}
			if (dia >= 23) {
				System.out.println("Seu signo é de: Escorpião.");
			}
			break;
		case 11:
			if (dia <= 21) {
				System.out.println("Seu signo é de: Escorpião.");
			}
			if (dia >= 22) {
				System.out.println("Seu signo é de: Sagitário.");
			}
			break;
		case 12:
			if (dia <= 21) {
				System.out.println("Seu signo é de: Sagitário.");
			}
			if (dia >= 22) {
				System.out.println("Seu signo é de: Capricórnio.");
			}
		}
	}
}
