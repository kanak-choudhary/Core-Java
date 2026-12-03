// Print the square of numbers from 1 to N.

import java.util.Scanner;

public class printSqure {
    public static void main(String[] args) {
        

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            System.out.println(i * i);
        }
        
        sc.close();

    }
}
