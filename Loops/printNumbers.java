import java.util.Scanner;

public class printNumbers {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter starting number: ");
        int start = sc.nextInt();

        System.out.print("Enter ending number: ");
        int end = sc.nextInt();

        for (int i = start; i <= end; i++) {
            System.out.println(i);
        }
        System.out.println("loop end");
        sc.close();
    }
}