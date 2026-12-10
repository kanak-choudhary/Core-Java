public class countVowCon {
    public static void main(String[] args) {

        String str = "Java Programming";       

        int vowels = 0;
        int consonants = 0;

        for (int i = 0; i < str.length(); i++) { // J

            char ch = Character.toLowerCase(str.charAt(i));  // {j}

            if (ch >= 'a' && ch <= 'z') { 

                if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                    vowels++;
                }
                 else {     // j
                    consonants++; 
                }
            }
        }
        
        int Totalcount=vowels+consonants;

        System.out.println("Total Vowels: " + vowels);

        System.out.println("Total Consonants: " + consonants);
        
        System.out.println("Total character "+ Totalcount );

    }
}
