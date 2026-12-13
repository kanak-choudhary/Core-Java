
import java.util.Scanner;


public class vote18 {

    public static void main(String[] args) {

        Scanner sc=new Scanner(System.in);

        System.out.print("Enter your age :");
        int age =sc.nextInt();
       
            if (age < 0) {
                System.out.println("invalid age");
            } else if (age < 18) {
                System.out.println("you are not eligible for vote");
            } else if (age >= 18) {
                System.out.println("you are eligible for vote");
            }
sc.close();
     

    }
    
}
