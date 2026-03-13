package br.edu.fatecpg.tecprog;

import java.util.Scanner;

public class Array1 {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		int[] nums = new int[10];

		for (int i = 0; i < 10; i++) {
			System.out.print("Digite o " + (i + 1) + "º número: ");
			nums[i] = scan.nextInt();
		}

		for (int i = 0; i < 10; i++) {
			if (nums[i] % 2 == 0) {
				nums[i] += 1;
			} else {
				nums[i] -= 1;
			}
		}
		System.out.println("Os valores atualizados são:");
		for (int n : nums) {
			System.out.print(n + " ");
		}
		scan.close();
	}
}