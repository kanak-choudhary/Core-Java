// 1. Print numbers from 1 to N using a for loop

import java.util.Scanner;

class print1ToN {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter N: ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            System.out.println(i);
        }
        
      System.out.println("loop end ");

        sc.close();
    }
}