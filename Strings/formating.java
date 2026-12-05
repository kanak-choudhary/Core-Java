
public class formating {

    public static void main(String[] args) {

        String name = "Rahul";
        int age = 22;

        String result = String.format(
                "My name is %d and my age %s is",
                age,name
        );
        
        System.out.println(result);
    }
}
