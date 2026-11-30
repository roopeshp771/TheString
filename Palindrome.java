import java.util.Scanner;
public class Palindrome{
    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);
        String str = obj.nextLine();
        String rev = "";
        for(int i = str.length() - 1;i>= 0; i--){
            rev  = rev + str.charAt(i);
        }
        if(str.equals(rev)){
            System.out.println("is a Palindrome");
        }
        else{
        System.out.println("is not a palindrome");
        }
    }
}