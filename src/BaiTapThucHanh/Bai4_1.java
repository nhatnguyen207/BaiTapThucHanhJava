package BaiTapThucHanh;

public class Bai4_1 {
	public static void printPascalTriangle(int size) {
		int[][] triangle = createPascalTriangle(size);

		for (int i = 0; i < triangle.length; i++) {
			for (int j = 0; j < triangle[i].length; j++) {
				System.out.print(triangle[i][j] + " ");
			}
			System.out.println();
		}
	}

	public static void print2Dmatrix(int[][] matrix) {
		for (int i = 0; i < matrix.length; i++) {
			for (int j = 0; j < matrix[i].length; j++) {
				System.out.print(matrix[i][j] + " ");
			}
			System.out.println();
		}
	}

	public static int[][] createPascalTriangle(int size) {
		int[][] triangle = new int[size][];

		for (int i = 0; i < size; i++) {
			triangle[i] = new int[i + 1];
			triangle[i][0] = 1;
			triangle[i][i] = 1;

			for (int j = 1; j < i; j++) {
				triangle[i][j] = triangle[i - 1][j - 1] + triangle[i - 1][j];
			}
		}

		return triangle;
	}

	public static int[][] createPascalTriangle(int[] diagonalValues) {
		int n = diagonalValues.length;
		int[][] triangle = new int[n][];

		for (int i = 0; i < n; i++) {
			triangle[i] = new int[i + 1];

			// Gán giá trị cuối dòng (đường chéo)
			triangle[i][i] = diagonalValues[i];

			// Tính ngược về bên trái
			for (int j = i - 1; j >= 0; j--) {
				triangle[i][j] = triangle[i][j + 1] - 1;
			}
		}             

		return triangle;
	}

	public static void main(String[] args) {
		// a + c
		System.out.println("Pascal Triangle:");
		printPascalTriangle(5);

		// d
		int[] diagonal = { 1, 5, 2, 0 };
		int[][] result = createPascalTriangle(diagonal);

		System.out.println("\nCustom Triangle:");
		print2Dmatrix(result);
	}

}
