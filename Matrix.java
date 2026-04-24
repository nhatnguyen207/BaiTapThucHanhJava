package BaiTapThucHanh;

import java.util.Scanner;

public class Matrix {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Nhap vao so dong cua ma tran ");
		int n = sc.nextInt();
		System.out.println("Nhap vao so cot cua ma tran ");
		int m = sc.nextInt();
		int[][] matrix1 = new int[n][m];
		for (int i = 0; i < n; i++) {
			for (int j = 0; j < m; j++) {
				System.out.println("Nhap ma tran tai dong " + i + " Va tai cot " + j);
				matrix1[i][j] = sc.nextInt();
			}
		}
		for (int i = 0; i < n; i++) {
			for (int j = 0; j < m; j++) {
				System.out.print(matrix1[i][j] + " ");
			}
			System.out.println();
		}
	}
}