package BaiTapThucHanh;

import java.util.Scanner;

public class Bai3 {
	public static void main(String[] args) {
		Scanner hihi = new Scanner(System.in);
		System.out.println("Nhap vao so phan tu cua mang");
		int n = hihi.nextInt();
		int[] mang = new int[n];
		System.out.println("Mang So nguyen co " + n + " phan tu la ");
		for (int i = 0; i < n; i++) {
			mang[i] = hihi.nextInt();
		}
		int max = MaxCuaMang(mang);
		int min = MinCuaMang(mang);
		int i = FirstMax(mang);
		int tong = TongMax(mang);
		System.out.println(" Gia tri lon nhat cua mang la " + max);
		System.out.println(" Gia tri nho nhat cua mang la " + min);
		System.out.println(" Vi tri dau tien co gia tri lon nhat cua phan tu trong mang la " + i);
		System.out.println(" Tong cua cac gia tri lon nhat trong mang so nguyen tren la " + tong);
	}

	public static int MaxCuaMang(int[] mang) {
		int max = mang[0];
		for (int i = 1; i < mang.length; i++) {
			if (mang[i] > max)
				max = mang[i];

		}
		return max;

	}

	public static int MinCuaMang(int[] mang) {
		int min = mang[0];
		for (int i = 1; i < mang.length; i++) {
			if (mang[i] < min)
				min = mang[i];

		}
		return min;
	}

	public static int FirstMax(int[] mang) {
		int max = MaxCuaMang(mang);
		for (int i = 0; i < mang.length; i++) {
			if (mang[i] == max)
				return i;
		}
		return -1;
	}

	public static int TongMax(int[] mang) {
		int max = MaxCuaMang(mang);
		int tong = 0;
		for (int x : mang)
			if (x == max) {
				tong += max;
			}

		return tong;
	}


}
