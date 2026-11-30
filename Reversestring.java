import java.util.Scanner;
public class Reversestring{
    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);
        String str = obj.nextLine();
        String rev = "";
        for(int i = str.length() - 1;i>= 0; i--){
            rev  = rev + str.charAt(i);
        }
        System.out.println(rev);
    }
}