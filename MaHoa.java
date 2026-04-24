package BaiTapThucHanh;

import java.util.Scanner;

public class MaHoa {
	
	
	public static String encode(String s) {
	    int n = 5;
	    
	    // Tính số hàng
	    int rows = s.length() / n;
	    if (s.length() % n != 0)
	        rows += 1;

	    // Tạo bảng 2D và điền chuỗi vào theo HÀNG
	    char[][] grid = new char[rows][n];
	    int idx = 0;
	    for (int row = 0; row < rows; row++)
	        for (int col = 0; col < n; col++) {
	            if (idx < s.length())
	                grid[row][col] = s.charAt(idx++);
	            else
	                grid[row][col] = ' '; // Ô trống cuối bảng
	        }

	    // Đọc bảng theo CỘT
	    String result = "";
	    for (int col = 0; col < n; col++)
	        for (int row = 0; row < rows; row++)
	            result += grid[row][col];

	    return result.replace(' ', '-');
	}
	    

	    public static String decode(String s) {
	        int n = 5;
	        
	   
	        s = s.replace('-', ' ');

	        int rows = s.length() / n;
	        char[][] grid = new char[rows][n];
	        int idx = 0;

	        for (int col = 0; col < n; col++)
	            for (int row = 0; row < rows; row++)
	                grid[row][col] = s.charAt(idx++);

	
	        String result = "";
	        for (int row = 0; row < rows; row++)
	            for (int col = 0; col < n; col++)
	                result += grid[row][col];

	        return result.trim();
	    }

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        System.out.print("Nhap chuoi: ");
	        String s = sc.nextLine();

	        String encoded = encode(s);
	        System.out.println("Ma hoa: " + encoded);

	        String decoded = decode(encoded);
	        System.out.println("Giai ma: " + decoded);
	    }
	}
	
