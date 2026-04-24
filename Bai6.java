package BaiTapThucHanh;


	import java.util.Scanner;

	public class Bai6 {
//	    public static void main(String[] args) {
//	        Scanner sc = new Scanner(System.in);
//	        int n = 5; 
//
//	        System.out.print("Nhập chuỗi s: ");
//	        String s = sc.nextLine();
//
//	      
//	        String encoded = encode(s, n);
//	        System.out.println("Chuỗi mã hóa: " + encoded  );
//
//	  
//	        String decoded = decode(encoded, n);
//	        System.out.println("Chuỗi giải mã: " + decoded.trim() );
//	    }
//
//	   
//	    public static String encode(String s, int n) {
//	        int rows = (int) Math.ceil((double) s.length() / n);
//	        char[][] matrix = new char[rows][n];
//	        
//	     
//	        int charIdx = 0;
//	        for (int i = 0; i < rows; i++) {
//	            for (int j = 0; j < n; j++) {
//	                if (charIdx < s.length()) matrix[i][j] = s.charAt(charIdx++);
//	                else matrix[i][j] = ' '; 
//	            }
//	        }
//
//	        StringBuilder res = new StringBuilder();
//	        for (int j = 0; j < n; j++) {
//	            for (int i = 0; i < rows; i++) {
//	                res.append(matrix[i][j]);
//	            }
//	        }
//	        return res.toString();
//	    }
//
//	    public static String decode(String s, int n) {
//	        int rows = s.length() / n;
//	        char[][] matrix = new char[rows][n];
//
//	        int charIdx = 0;
//	        for (int j = 0; j < n; j++) {
//	            for (int i = 0; i < rows; i++) {
//	                matrix[i][j] = s.charAt(charIdx++);
//	            }
//	        }
//
//	        StringBuilder res = new StringBuilder();
//	        for (int i = 0; i < rows; i++) {
//	            for (int j = 0; j < n; j++) {
//	                res.append(matrix[i][j]);
//	            }
//	        }
//	        return res.toString();
//	    }
//	}
//    public static String mahoa(String s, int n) {
//    String res = "";
//    // Duyệt từng cột từ 0 đến n-1
//    for (int j = 0; j < n; j++) {
//        // Duyệt các ký tự thuộc cột j (cách nhau đúng n đơn vị)
//        for (int i = j; i < s.length() || i % n == j; i += n) {
//            if (i < s.length()) res += s.charAt(i);
//            else res += "-";
//            
//            // Dừng lại khi đã lấp đầy đủ hàng cho cột này
//            if (res.length() % ((s.length() + n - 1) / n * (j + 1)) == 0) break; 
//        }
//    }
//    // Cách viết trên hơi rối não, hãy dùng cách dưới đây là GỌN và DỄ HIỂU nhất:
//    return simplifyEncode(s, n);
//}
		
	
	}


