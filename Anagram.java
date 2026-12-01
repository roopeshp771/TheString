import java.util.Scanner;
import java.util.Arrays;
public class Anagram {
    public static void main(String[] args){
        Scanner obj = new Scanner(System.in);
        String str1 = obj.nextLine().toLowerCase();
        String str2 = obj.nextLine().toLowerCase();
        char[] a = str1.toCharArray();
        char[] b = str2.toCharArray();
        Arrays.sort(a);
        Arrays.sort(b);
        if(Arrays.equals(a,b)){
            System.out.println("Anagram");
        } else{
            System.out.println("not Anagram");
        }
    }
}
