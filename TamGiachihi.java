package BaiTapThucHanh;

public class TamGiachihi {
	public static void main(String[] args) {
		int mang1[] = {5,2,1,3};
		int n = mang1.length;
		int mang[][] = new int[n][];
		for (int i = 0; i < n; i++) {
			mang[i] = new int [ i + 1 ];
			mang[i][i] = mang1[i];
			for (int j = i-1; j>=0; j--) {
			  mang[i][j] = mang[i][j + 1] - 1;
			}
			
			
		}
		System.out.println("Ta co mang tam giac la ");
		for (int i = 0; i < n; i++) {
			for (int j = 0; j <= i; j++) {
				System.out.print(mang[i][j] + "\t");
			}
			System.out.println();
		}
		
	}

}
