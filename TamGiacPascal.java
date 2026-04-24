package BaiTapThucHanh;

import java.util.Scanner;

public class TamGiacPascal {
	// cau a
//	public static void main(String[] args) {
//		
//		Scanner sc = new Scanner(System.in);
//		System.out.println("nhap vao so dong cua ma tran ");
//		int m = sc.nextInt();
//		System.out.println("nhap vao so cot cua ma tran ");
//		int n = sc.nextInt();
//		System.out.println(" ma tra co " + m + " dong va " + n + " cot la");
//		int matrix [][] = new int [m][n];
//		for (int i = 0; i < m; i++) {
//			for (int j = 0; j < n; j++) {
//				System.out.println("nhap ma tran tai dong " + i + " va cot " + j);
//				matrix[i][j] = sc.nextInt();
//				
//			}
//			
//		}
//		for (int i = 0; i < m; i++) {
//			for (int j = 0; j <n; j++) {
//				System.out.print(matrix[i][j] + " ");
//				
//			}
//			System.out.println();
//			
//		}
//	}
//	 // cau b
//	
//}


	    public static void main(String[] args) {
	        // Khai báo đường chéo mục tiêu
	        int[] diagonal = {5, 2, 1, 3};
	        int n = diagonal.length;

	        // Khởi tạo mảng răng cưa
	        int[][] triangle = new int[n][];

	        for (int i = 0; i < n; i++) {
	            // Khởi tạo số cột cho mỗi dòng (dòng 1 có 1 cột, dòng 2 có 2 cột...)
	            triangle[i] = new int[i + 1];
	            
	            // Gán phần tử cuối cùng của dòng bằng giá trị trong đường chéo
	            triangle[i][i] = diagonal[i];
	            
	            // Tính ngược lại các phần tử đứng trước bằng cách trừ đi 1
	            for (int j = i - 1; j >= 0; j--) {
	                triangle[i][j] = triangle[i][j + 1] - 1;
	            }
	        }

	        // In kết quả ra màn hình
	        System.out.println("Kết quả tam giác:");
	        for (int i = 0; i < n; i++) {
	            for (int j = 0; j <= i; j++) {
	                System.out.print(triangle[i][j] + "\t");
	            }
	            System.out.println();
	        }
	    }
	}

