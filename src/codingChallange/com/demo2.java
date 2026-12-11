package codingChallange.com;

import java.util.Scanner;

public class demo2 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter length of the array");
		int n = sc.nextInt();
		int[] arr = new int[n];
		for(int i = 0; i < n; i++) {
			for(int j = 0; j < n; j++) {
				int[][] c = null;
				c[i][j] = 0;
				for(int k = 0; k < n;k++) {
					int[][] a = null;
					c[i][j] = c[i][j] + a[i][k];
				}
			}
		}
	}

}
