package session4.exercise04;

import java.util.Scanner;

public class BT4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhập số lượng phần tử của mảng: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Mảng không có phần tử");
            return;
        }

        int[] arr = new int[n];
        System.out.println("Nhap vao cac phan tu cua mang");
        for (int i = 0; i < n; i++) {
            System.out.printf("Phan tu thu %d: ", i);
            arr[i] = sc.nextInt();
        }

        separateEvenOdd(arr, n);

        System.out.println("Mảng sau khi sắp xếp (chẵn trước, lẻ sau):");
        for (int e : arr) {
            System.out.printf("%d ", e);
        }
    }

    public static void separateEvenOdd(int[] arr, int n) {
        int[] result = new int[n];
        int index = 0;

        for (int i = 0; i < n; i++) {
            if (arr[i] % 2 == 0) {
                result[index++] = arr[i];
            }
        }

        for (int i = 0; i < n; i++) {
            if (arr[i] % 2 != 0) {
                result[index++] = arr[i];
            }
        }

        for (int i = 0; i < n; i++) {
            arr[i] = result[i];
        }
    }
}