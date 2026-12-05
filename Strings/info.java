
public class info {

    public static void main(String[] args) {

        // String name = "kanak choudhary";
        // String city = "Balaghat";
        // String course = "Java Programming";
        // System.out.println(name);
        // System.out.println(city);
        // System.out.println(course);
        
        String s1 = "Java";

        String s2 = new String("Java");

        String s3 = s2.intern();

        System.out.println(s1 == s2);
        
        System.out.println(s1 == s3);
    }
}


