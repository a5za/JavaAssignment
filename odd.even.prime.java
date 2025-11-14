package com.mycompany.avg;
import java.util.Scanner;
public class starShape {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = input.nextInt();

        System.out.println("1) Add only the odd numbers");
        System.out.println("2) Add only the even numbers");
        System.out.println("3) Add only the prime numbers");
        System.out.println("4) Find the average of the odd and even numbers");

        System.out.print("Enter your choice (1-4): ");
        int choice = input.nextInt();

        int oddSum = 0;
        int evenSum = 0;
        int primeSum = 0;

        for (int i = 1; i <= num; i++) {
            if (i % 2 != 0)
                oddSum += i;
            else
                evenSum += i;

            int count = 0;
            for (int j = 1; j <= i; j++) {
                if (i % j == 0)
                    count++;
            }
            if (count == 2)
                primeSum += i;
        }

        if (choice == 1)
            System.out.println("Sum of odd numbers = " + oddSum);
        else if (choice == 2)
            System.out.println("Sum of even numbers = " + evenSum);
        else if (choice == 3)
            System.out.println("Sum of prime numbers = " + primeSum);
        else if (choice == 4) {
            double avg = (oddSum + evenSum) / 2.0;
            System.out.println("Average of odd and even sums = " + avg);
        } else
            System.out.println("Invalid choice!");
    }
}