package BaiTapThucHanh;

public class Bai1 {public int [] arrayPlus(int[] mang1, int[] mang2) {
	int maxlenght = Math.max(mang1.length, mang2.length);
	int[] mangmoi = new  int[maxlenght];
	for (int i = 0; i < maxlenght; i++) {
	int	mang1moi = (i < mang1.length) ? mang1[i] : 0;
	int	mang2moi = (i < mang2.length) ? mang2[i] : 0;	
	mangmoi[i]  =  mang1moi +   mang2moi;
	}
	
	return mangmoi;
	
}
public static void main(String[] args) {
	Bai1 utils = new Bai1();
	int[] a = { 1, 2, 3, 8, 9 };
	int[] b = {4,5,3};
	int[] tong = utils.arrayPlus(a, b);

	System.out.print("Kết quả cộng mảng: ");
	for (int x : tong) {
		System.out.print(x + " ");
	}

}


}
