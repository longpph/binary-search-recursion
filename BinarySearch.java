import java.util.Arrays;

public class BinarySearch {
    public static int binarySearch(int[] arr, int left, int right, int value) {
        if (left > right) {
            return -1;
        }
        int middle = (left + right) / 2;
        if (arr[middle] == value) {
            return middle;
        }

        if (arr[middle] < value) {
            return binarySearch(arr, middle + 1, right, value);
        }

        if (arr[middle] > value) {
            return binarySearch(arr, left, middle - 1, value);
        } else {
            return middle;
        }
    }

    public static void main(String[] args) {
        int[] arr = { 1, 2, 5, 3, 4, 7, 9, 6, 8 };
        Arrays.sort(arr);

        System.out.print("Array sau khi sắp xếp: ");
        for (int x : arr) {
            System.out.print(x + " ");
        }

        int index = binarySearch(arr, 0, arr.length -1, 6);
        if (index != -1) {
            System.out.println("Tìm thấy tại vị trí: " + index);
        } else {
            System.out.println("Không tìm thấy!");
        }
    }
}