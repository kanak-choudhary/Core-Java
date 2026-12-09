public class findlength {
    public static void main(String[] args) {
        
        String str="java";
        
        int count=0;

        for(int i=0; i< str.toCharArray().length; i++){ // {j,a,v,a}
            count++;
        }

        System.out.println("length : "+ count);
    }
}
