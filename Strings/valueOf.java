
public class valueOf {

    public static void main(String[] args) {

        int age = 22;
        double price = 99.50;
        boolean isActive = true;
        char grade = 'A';

        String s1 = String.valueOf(age);

        String s2 = String.valueOf(price);

        String s3 = String.valueOf(isActive);

        String s4 = String.valueOf(grade);
        
        System.out.println(s1);

        System.out.println(s2);

        System.out.println(s3);
        
        System.out.println(s4);
    }
}
