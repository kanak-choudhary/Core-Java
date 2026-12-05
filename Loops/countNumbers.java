import java.util.Scanner;

public class countNumbers {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        int count = 0;

        for (int i = 1; i <= n; i++) {
            count++;
        }
        System.out.println("loop end");
        
        System.out.println("Total count = " + count);

        sc.close();
    }
}