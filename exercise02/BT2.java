package session4.exercise02;

import java.util.Scanner;

public class BT2 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhap so hang cua mang: ");
        int n = sc.nextInt();
        System.out.println("Nhap so cot cua mang: ");
        int m = sc.nextInt();

        int [][] arr = new int[n][m];
        int sumOdd = 0;
        int sumEven = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                System.out.printf("Phan tu [%d][%d]: ", i, j);
                arr[i][j] = sc.nextInt();
                if (arr[i][j] % 2 == 0) {
                    sumEven += arr[i][j];
                }
                else {
                    sumOdd += arr[i][j];
                }
            }
        }
        System.out.println("Tong cac so chan la: " + sumEven);
        System.out.println("Tong cac so le la: " + sumOdd);
    }
}
