package BaiTapThucHanh;

import java.util.Scanner;

public class BaiTapThu {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("So phan tu cua nang la");
		int n = sc.nextInt();
		int mang []	= new int [n] ;
		
		
		
		System.out.println("mang so nguyen co " + n + " Phan tu la");
		for (int i = 0; i < n; i++) {
			mang[i] = sc.nextInt();
			
		}
		int max = MaxCuaMang(mang);
		int i = FirstMax(mang);
		System.out.println("Gia tri lon nhat cua mang la "+ max);
		System.out.println("vi tri dau tien cua gia tri max cua mang la	 "+ i);
		
	}
	public static int MaxCuaMang(int[] mang) {
		int max = mang[0];
		for (int i = 1; i < mang.length; i++) {
			if (mang[i] > max)
				max = mang[i];

		}
		return max;

	}
	public static int FirstMax(int[] mang) {
		int max = MaxCuaMang(mang);
		for (int i = 0; i < mang.length; i++) {
			if (mang[i] == max)
				return i;
			
		}
	
	return -1;
	}
	   
	

}

