package BaiTapThucHanh;
import java.text.DecimalFormat;
public class Bai8 {
	


	    public static void main(String[] args) {
	        long number = 1132422323L;
	        
	        System.out.println("Định dạng: " + formatNumber(number));
	    }

	    public static String formatNumber(long n) {
	        // Sử dụng mẫu định dạng chuẩn: #,###
	        DecimalFormat df = new DecimalFormat("#,###");
	        return df.format(n);
	    }
	}


