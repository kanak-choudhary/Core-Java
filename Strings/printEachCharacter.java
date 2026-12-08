public class printEachCharacter{
    
    public static void main(String[] args) {
        
        String str="kanak";
         int Totalcount=0;

        for(int i=0; i<str.length(); i++){
            System.out.print(str.charAt(i));
            Totalcount++;
        }
        System.out.println(Totalcount);
    }
}