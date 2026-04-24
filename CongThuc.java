package BaiTapThucHanh;

import java.util.Scanner;

public class CongThuc {
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("nhap vao so nguyen n ");
		int n = sc.nextInt();
		System.out.println("nhap vao so nguyen x ");
		int x = sc.nextInt();
		int P =  luyThua( n,  x);
		System.out.println("ket qua cau 1 " +P);

	
	    

}

	//cau1
	public static int luyThua(int n, int x) {
		int P=1;
		for (int i=1; i<=n; i++) {
			P+=Math.pow(-x, i);
			
		}
		return P;
	}
	//cau2
	
	
	public static double giaithua(int k) {
		double a=1;
		for(int i=2; i<=k; i++) {
			a*=i;
		}
		return a;
	}
	
	public static double luongGiac(int n, int x) {
		double ct = Math.pow(-1, n)*Math.pow(x, 2*n+1)/(giaithua(2*n+1));
		double sigma = Math.pow(x, 2*n+1)/(2*n+1);
		do {
			
			
		} while
			
//				
						
		
	
			
		
	

//	public class CongThuc {
//	    public static void main(String[] args) {
//	        Scanner sc = new Scanner(System.in);
//	        System.out.print("Nhập x: ");
//	        double x = sc.nextDouble();
//	        System.out.print("Nhập epsilon: ");
//	        double epsilon = sc.nextDouble();
//
//	        double sum = x, term = x;
//	        int n = 0;
//
//	        do {
//	            term *= -x * x / ((2 * n + 2) * (2 * n + 3));
//	            sum += term;
//	            n++;
//	        } while (Math.abs(term) >= epsilon);
//
//	        System.out.println("sin(" + x + ") ≈ " + sum);
//	        sc.close();
//	    }
//	}
		
	
	
	
	
	
	
	
	
	
				

	

			

	
	
	
	
	
						
	
	
	
	
	
	
	
	
	

