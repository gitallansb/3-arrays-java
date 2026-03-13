package br.edu.fatecpg.tecprog;

import java.util.Scanner;

public class Array2 {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		int[] nums = new int[10];
		int qtdp = 0, qtdi = 0;
		String par = "", impar = "";

		for (int i = 0; i < 10; i++) {
			System.out.print("Digite o " + (i + 1) + "º valor: ");
			nums[i] = scan.nextInt();

			if (nums[i] % 2 == 0) {
				qtdp++;
				par += nums[i] + " ";
			} else {
				qtdi++;
				impar += nums[i] + " ";
			}
		}
		System.out.println("Total pares: " + qtdp);
		System.out.println("Números pares: " + par);
		System.out.println("Total ímpares: " + qtdi);
		System.out.println("Números ímpares: " + impar);
		scan.close();
	}
}