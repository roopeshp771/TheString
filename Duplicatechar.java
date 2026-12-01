import java.util.Scanner;
public static void main(String[] args){
    Scanner obj = new Scanner(System.in);
    String str = obj.nextLine();
    for(int i = 0; i < str.length(); i++){
        int count = 0;
        char ch = str.charAt(i);
        for(int j =0 ; j < str.length();j++){
            char hi = str.charAt(j);
            if(ch == hi){
                count++;
            }
        }
        if(count > 1){
        System.out.println(count);
    }
}
}