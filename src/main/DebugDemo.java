package main;

import java.util.Scanner;

public class DebugDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhập số n: ");
        int n = sc.nextInt();

        int sum = 0;

        for (int i = 1; i <= n; i++) {
            sum += i;

            
            System.out.println("i = " + i + ", sum = " + sum);
        }

        
        if (n > 5) {
            sum = sum + 10; 
        }

        System.out.println("Tổng = " + sum);
    }
}