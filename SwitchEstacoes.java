package SwitchCase;

import java.util.Scanner;

public class SwitchEstacoes {
	public static void main(String[] args) {
		int mes;
		
		Scanner ler = new Scanner(System.in);
		
		System.out.println("Informe o mês: (1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12.)");
		mes = ler.nextInt();
		ler.close();
		
		switch (mes) {
		case 1:
			System.out.println("A estação é: Verão.");
			break;
		case 2:
			System.out.println("A estação é: Verão.");
			break;
		case 3:
			System.out.println("A estação é: Outono.");
			break;
		case 4:
			System.out.println("A estação é: Outono.");
			break;
		case 5:
			System.out.println("A estação é: Outono.");
			break;
		case 6:
			System.out.println("A estação é: Inverno.");
			break;
		case 7:
			System.out.println("A estação é: Inverno.");
			break;
		case 8: 
			System.out.println("A estação é: Inverno.");
			break;
		case 9:
			System.out.println("A estação é: Primavera.");
			break;
		case 10:
			System.out.println("A estação é: Primavera.");
			break;
		case 11:
			System.out.println("A estação é: Primavera.");
			break;
		case 12:
			System.out.println("A estação é: Verão.");
			default:
				System.out.println("Mês inserido é inválido!");
		}
	}

}



