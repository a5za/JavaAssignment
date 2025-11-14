package com.mycompany.avg;
import java.util.Scanner;
public class Avg {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("How many numbers? ");
        int n = sc.nextInt();

        int[] a = new int[n];
        for (int i = 0; i < a.length; i++) {
            System.out.print("Enter number " + (i+1) + ": ");
            a[i] = sc.nextInt();
        }

        System.out.print("Original numbers: ");
        for (int i = 0; i < a.length; i++) System.out.print(a[i] + " ");
        System.out.println();

        System.out.print("Odd numbers: ");
        for (int i = 0; i < a.length; i++) if (a[i] % 2 != 0) System.out.print(a[i] + " ");
        System.out.println();

        System.out.print("Even numbers: ");
        for (int i = 0; i < a.length; i++) if (a[i] % 2 == 0) System.out.print(a[i] + " ");
        System.out.println();

        System.out.print("Prime numbers: ");
        for (int i = 0; i < a.length; i++) {
            int num = a[i];
            if (num < 2) continue;
            boolean prime = true;
            for (int j = 2; j < num; j++) {
                if (num % j == 0) { prime = false; break; }
            }
            if (prime) System.out.print(num + " ");
        }
        System.out.println();
    }
}