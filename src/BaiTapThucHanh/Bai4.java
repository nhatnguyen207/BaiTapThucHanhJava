package BaiTapThucHanh;

public class Bai4 {
	public static void main(String[] args) {
        System.out.println("--- Câu a & c: Tam giác Pascal (Size = 5) ---");
        printPascalTriangle(5);

        System.out.println("\n--- Câu d: Ma trận dựa trên mảng đường chéo {1, 5, 2, 0} ---");
        int[] diagonalInput = {1, 5, 2, 0};
        int[][] customMatrix = createPascalTriangle(diagonalInput);
        print2Dmatrix(customMatrix);
    }

    // a. Hiển thị tam giác Pascal
    public static void printPascalTriangle(int size) {
        int[][] triangle = createPascalTriangle(size);
        print2Dmatrix(triangle);
    }

    // b. Hiển thị ma trận số nguyên 2 chiều bất kỳ
    public static void print2Dmatrix(int[][] matrix) {
        if (matrix == null) return;
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                // Sử dụng %4d để các con số thẳng hàng khi in
                System.out.printf("%4d", matrix[i][j]);
            }
            System.out.println();
        }
    }

    // c. Tạo ma trận tam giác Pascal truyền thống
    public static int[][] createPascalTriangle(int size) {
        int[][] matrix = new int[size][];
        for (int i = 0; i < size; i++) {
            matrix[i] = new int[i + 1];
            matrix[i][0] = 1;
            matrix[i][i] = 1;
            for (int j = 1; j < i; j++) {
                matrix[i][j] = matrix[i - 1][j - 1] + matrix[i - 1][j];
            }
        }
        return matrix;
    }

    // d. Tạo ma trận dựa trên mảng đường chéo và quy luật cộng 1
    public static int[][] createPascalTriangle(int[] diagonalValues) {
        int n = diagonalValues.length;
        int[][] matrix = new int[n][];
        for (int i = 0; i < n; i++) {
            matrix[i] = new int[i + 1];
            matrix[i][i] = diagonalValues[i]; // Gán giá trị đường chéo
            
            // Tính ngược lại các giá trị phía trước trên cùng dòng
            // cột trước = cột sau - 1
            for (int j = i - 1; j >= 0; j--) {
                matrix[i][j] = matrix[i][j + 1] - 1;
            }
        }
        return matrix;
    }


}
