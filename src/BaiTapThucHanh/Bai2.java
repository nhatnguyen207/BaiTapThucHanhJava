package BaiTapThucHanh;

import java.util.Scanner;

public class Bai2 {
	public static boolean SoNguyenTo(int n) {
	if (n <= 1)
		return false;
	if (n <= 3)
		return true;

	for (int i = 2; i < Math.sqrt(n); i++) {
		if (n % i == 0)
			return false;
	}
	return true;
}

public static int DemSo(int n) {
	n = Math.abs(n);					
	if (n == 0)
		return 1;
	return String.valueOf(n).length();
}

public static void main(String[] args) {
	Scanner hihi = new Scanner(System.in);
	System.out.println("Nhap vao so nguyen n");
	if (!hihi.hasNextInt()) {
		System.out.println("Nhap so bi sai yeu cau");
		return;
	}
	int n = hihi.nextInt();
	if (n % 2 == 0)
		System.out.println(n + "  la so chan ");
	else
		System.out.println(n + "  la so ler ");
	if (SoNguyenTo(n)) {
		System.out.println(n + " la so nguyen to ");
	} else {
		System.out.println(n + " khong phai la so nguyen to  ");
	}
	System.out.println("so chu so cua " + n + " la " + DemSo(n));

}



}
