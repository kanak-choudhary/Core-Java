
public class newKeyword {

    public static void main(String[] args) {

        String s1 = "java";

        String s2 = new String("java"); // String objects explicitly

        System.out.println(s1);
        System.out.println(s2);

        System.out.println(s1 == s2);  // == compares references
        System.out.println(s1.equals(s2));  // equals() compares String 

    }
}
