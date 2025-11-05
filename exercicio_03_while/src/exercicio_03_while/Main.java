package exercicio_03_while;

import java.util.Locale;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {

		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);

		int alcool = 0;
		int gasolina = 0;
		int diesel = 0;
		int codigo = 0;

		System.out.println("1- Alcool");
		System.out.println("2- gasolina");
		System.out.println("3- diesel");
		System.out.println("4- fim");

		System.out.println("digite o codigo do seu combustivel");
		codigo = sc.nextInt();

		while (codigo != 4) {

			if (codigo == 1) {
				alcool++;
			} else if (codigo == 2) {
				gasolina++;
			} else if (codigo == 3) {
				diesel++;
			}

			System.out.println("digite o codigo do seu combustivel");
			codigo = sc.nextInt();

		}
		System.out.printf("Muito obrigado %n Alcool: %d%n Gasolina: %d%n Diesel: %d", alcool, gasolina, diesel);
		sc.close();
	}

}
