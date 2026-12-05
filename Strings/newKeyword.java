
public class newKeyword {

    public static void main(String[] args) {

        String s1 = "java";
        String s2 = "java";

        String s3 = new String("java");// String objects explicitly
        
        String s4 = new String("java");

        System.out.println(s1 == s2);
        System.out.println(s1 == s3);  // == compares references
        System.out.println(s3 == s4);
        System.out.println(s1.equals(s3));  // equals() compares String 

    
    }
}
