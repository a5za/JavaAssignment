package com.mycompany.avg;
import java.util.Scanner;
public class Avg {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n, choice;
        System.out.print("Enter number: ");
        n = sc.nextInt();
      System.out.println("-----------------------------------------------------------");
        System.out.println("1. Line");
        System.out.println("2. Vertical line");
        System.out.println("3. Square");
        System.out.println("4. Triangle (centered)");
        System.out.println("5. Inverted triangle (centered)");
        System.out.println("6. Left diagonal line");
        System.out.println("7. Right diagonal line");
        System.out.println("8. Diamond");
       System.out.println("-----------------------------------------------------------");
        System.out.print("Enter your choice: ");
        choice = sc.nextInt();
        System.out.println();
        switch(choice){
            case 1: 
                for(int i=0; i<n; i++){
                    System.out.print("* ");
                }
                break;            
            case 2:
                for(int i=0; i<n; i++){
                    System.out.println("*");
                }
                break;
            case 3:
                for(int i=0; i<n; i++){
                    for(int j=0; j<n; j++){
                        System.out.print("* ");
                    }
                    System.out.println();
                }
                break;
            case 4:
                for(int i=1; i<=n; i++){
                    for(int s=i; s<n; s++){
                        System.out.print(" ");
                    }
                    for(int j=1; j<=2*i-1; j++){
                        System.out.print("*");
                    }
                    System.out.println();
                }
                break;
            case 5:
                for(int i=n; i>=1; i--){
                    for(int s=n; s>i; s--){
                        System.out.print(" ");
                    }
                    for(int j=1; j<=2*i-1; j++){
                        System.out.print("*");
                    }
                    System.out.println();
                }
                break;
            case 6:
                for(int i=0; i<n; i++){
                    for(int s=i; s<n-1; s++){
                        System.out.print(" ");
                    }
                    System.out.println("*");
                }
                break;
            case 7:
                for(int i=0; i<n; i++){
                    for(int s=0; s<i; s++){
                        System.out.print(" ");
                    }
                    System.out.println("*");
                }
                break;
            case 8: 
                for(int i=1; i<=n; i++){
                    for(int s=i; s<n; s++){
                        System.out.print(" ");
                    }
                    for(int j=1; j<=2*i-1; j++){
                        System.out.print("*");
                    }
                    System.out.println();
                }
                for(int i=n-1; i>=1; i--){
                    for(int s=n; s>i; s--){
                        System.out.print(" ");
                    }
                    for(int j=1; j<=2*i-1; j++){
                        System.out.print("*");
                    }
                    System.out.println();
                }
                break;
            default:
                System.out.println("Wrong choice!");
                //Name:Abdullah Issa Al-Daarawish-(2020410031)
                //lecturer Name:Dr.Jalal Al-Kaswani
        }
    }
}