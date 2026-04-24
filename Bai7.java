package BaiTapThucHanh;


	public class Bai7 {
    public static void main(String[] args) {
        int[] arr1 = {1, 2, 3, 4, 5, 6};
        int[] arr2 = {3, 4, 5};

        System.out.println("Kết quả: " + contains(arr1, arr2));
    }

    public static boolean contains(int[] a, int[] b) {
        if (b.length == 0) return true; // Mảng rỗng luôn được coi là nằm trong
        
        // Chạy qua từng vị trí của mảng a
        for (int i = 0; i <= a.length - b.length; i++) {
            boolean match = true;
            // Kiểm tra xem đoạn tiếp theo có khớp với b không
            for (int j = 0; j < b.length; j++) {
                if (a[i + j] != b[j]) {
                    match = false;
                    break;
                }
            }
            if (match) return true;
        }
        return false;
    }
}


