package session4.exercise01;

import java.util.Scanner;

public class BT1 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhập số lượng phần tử của mảng: ");
        int n = sc.nextInt();
        int [] arr = new int[n];
        System.out.println("Nhap vao cac phan tu cua mang");
        for (int i = 0; i < n; i++) {
            System.out.printf("Phan tu thu %d: ", i);
            int tmp = sc.nextInt();
            arr[i] = tmp;
        }
        bubbleSort(arr, arr.length);
        System.out.println("Phan tu mang sau khi sap xep:");
        for (int e : arr) {
            System.out.printf("%d ", e);
        }
    }

    public static void bubbleSort(int[] arr, int n) {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                if (arr[j] < arr[j + 1]) {
                    int tmp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = tmp;
                }
            }
        }
    }
}
