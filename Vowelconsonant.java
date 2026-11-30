import java.util.Scanner;
public class Vowelconsonant{
    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);
        String str = obj.nextLine();
        int vowel = 0;
        int consonant = 0;
        for(int i = 0; i<str.length(); i++){
            char ch = str.charAt(i);
            if(ch >='a'&& ch<='z'){
                if(ch == 'a' || ch == 'e' || ch == 'i'|| ch =='o'|| ch == 'u'){
                    vowel++;
                }
                else{
                    consonant++;
                }
            }
        }
        System.out.println("vowels: " + vowel);
        System.out.println("consonant: "+ consonant);
    }
}