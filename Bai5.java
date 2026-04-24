package BaiTapThucHanh;

import java.util.Scanner;

public class Bai5 {
	// Câu a
	public static int CapSoNhana(int x, int n) {
		int Pa = 1;

		for (int i = 1; i <= n; i++) {
			Pa += Math.pow(x, i);
		}
		return Pa;
	}
	// cau b

	public static int CapSoNhanb(int x, int n) {
		int Pb = 1;
		for (int i = 1; i <= n; i++) {
			Pb += Math.pow(-x, i);
		}
		return Pb;
	}

	// cau c
	public static double CapSoNhanc(int x, int n) {
		double S = 1.0;
		long giaithua = 1;
		for (int i = 1; i <= n; i++) {
			giaithua *= i;
			S += Math.pow(x, i) / giaithua;

		}
		return  S;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Nhap vao so x = ");
		int x = sc.nextInt();
		System.out.println("Nhap vao so n = ");
		int n = sc.nextInt();
		int Pa = CapSoNhana(x, n);
		int Pb = CapSoNhanb(x, n);
		double S = CapSoNhanc(x, n);
		System.out.println("Cap so nhan tren bang " + Pa);
		System.out.println("Cap so nhan tren bang " + Pb);
		System.out.println("Cap so nhan tren bang " + S);
	}

}
