import java.util.Scanner;
public class Wordcount{
    public static void main(String[] args){
        Scanner obj = new Scanner(System.in);
        String str = obj.nextLine().trim();
        int count = 0;
        if(!str.isEmpty()){
            String[] word = str.split("\\s+");
            count = word.length;
        }
        System.out.println("count of words:"+ count);
}
}