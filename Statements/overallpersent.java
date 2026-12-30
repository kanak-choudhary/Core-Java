import java.util.Scanner;

public class overallpersent {
    public static void main(String[] args) {
        
        int maxmarks=300;
        Scanner sc=new Scanner(System.in);

        System.out.print("Enter marks of math subject : ");
        
        int maths=sc.nextInt();

        System.out.print("Enter marks of chemestry subject : ");      
        int chemestry=sc.nextInt();

        System.out.print("Enter marks of bio subject : ");

        int bio=sc.nextInt();
        int percent=(maths+chemestry+bio /maxmarks) *100;

        System.out.println("overall Percentage is : "+ percent);
                   

        
        

        
        sc.close();
    } 
}
