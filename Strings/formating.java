


public class formating {

    public static void main(String[] args) {
        String str=" java vs python ";

        String name = "Rahul ";

        int age = 22;

        String result = String.format(
                "My name is %d and my age %s is",
                age,name
        );

        System.out.println(name.trim());
        
        System.out.println(result);

        System.out.println(str.contains("kanak"));

        System.out.println(str.concat(" hii"));

    }
}
