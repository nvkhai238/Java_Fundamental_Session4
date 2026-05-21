package session4.exercise03;

import java.util.Scanner;

public class BT3 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhập số lượng phần tử của mảng: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Nhap vao cac phan tu cua mang");
        for (int i = 0; i < n; i++) {
            System.out.printf("Phan tu thu %d: ", i);
            int tmp = sc.nextInt();
            arr[i] = tmp;
        }
        selectionSort(arr, arr.length);
        System.out.println("Phan tu mang sau khi sap xep giam dan:");
        for (int e : arr) {
            System.out.printf("%d ", e);
        }

        System.out.println("\nNhap vao so can tim: ");
        int findNumb = sc.nextInt();

        // tim kiem tuyen tinh
        int findNumbIndex = -1;
        for (int i = 0; i < n; i++) {
            if (findNumb == arr[i]) {
                findNumbIndex = i;
                break;
            }
        }
        if (findNumbIndex == -1) {
            System.out.println("Khong tim thay");
        }
        else {
            System.out.printf("Tim kiem tuyen tinh: So %d co tai vi tri %d \n",findNumb, findNumbIndex);
        }

        findNumbIndex = binarySearch(arr, findNumb);
        if (findNumbIndex == -1) {
            System.out.println("Khong tim thay");
        }
        else {
            System.out.printf("Tim kiem nhi phan: So %d co tai vi tri %d\n",findNumb, findNumbIndex);
        }
    }

    public static void selectionSort(int[] arr, int n) {
        for (int i = 0; i < n - 1; i++) {
            int indx = i;
            for (int j = i + 1; j < n; j++) {
                if (arr[indx] < arr[j]) {
                    indx = j;
                }
            }
            int temp = arr[i];
            arr[i] = arr[indx];
            arr[indx] = temp;
        }
    }

    public static int binarySearch(int[] arr, int numb) {
        int left = 0;
        int right = arr.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (arr[mid] == numb) {
                return mid;
            }
            else if (arr[mid] > numb) {
                left = mid + 1;
            }
            else {
                right = mid - 1;
            }
        }
        return -1;
    }
}
