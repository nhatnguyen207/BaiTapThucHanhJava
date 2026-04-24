package BaiTapThucHanh;

import java.util.Scanner;

public class BaiTapMaHoa {

	public static String Mahoa(String chuoi) {
		int n = 5;
		// tính số hàng của ma trận chứa chuỗi
		int hang = chuoi.length() / n;
		if (chuoi.length() % n != 0)
			hang += 1;
		char[][] matrix = new char[hang][n];
		int index = 0;
		for (int i = 0; i < hang; i++)
			for (int j = 0; j < n; j++) {
				if (index < chuoi.length())
					matrix[i][j] = chuoi.charAt(index++);
				else
					matrix[i][j] = ' ';

			}
		String chuoimahoa = "";
		for (int j = 0; j < n; j++)
			for (int i = 0; i < hang; i++)
				chuoimahoa += matrix[i][j];
		return chuoimahoa.replace(' ', '-');

	}

	public static String GiaiMa(String chuoi) {
		int n = 5;
		chuoi = chuoi.replace('-', ' ');
		int hang = chuoi.length() / n;
		int index = 0;
		char matrix[][] = new char[hang][n];
		for (int j= 0; j < n; j++)
			for (int i= 0;i  < hang; i++) {
				matrix[i][j] = chuoi.charAt(index++);

			}
		String chuoigiaima = "";
		for (int i = 0; i < hang; i++)
			for (int j= 0; j < n; j++)
				chuoigiaima += matrix[i][j];
		return chuoigiaima.trim();
	}

	public static void main(String[] args) {
		Scanner hihi = new Scanner(System.in);
		System.out.println("nhap vao chuoi  ");
		String chuoi = hihi.nextLine();
		String Mahoa = Mahoa(chuoi);
		System.out.println("chuoi da duoc ma hoa la " + Mahoa(chuoi));
		String GiaiMa = GiaiMa(Mahoa);
		System.out.println("chuoi da giai ma la " + GiaiMa);

	}

}
