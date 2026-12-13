package DAY2;
import java.util.Scanner;
public class pallindromeString {
    public static void main(String args[]){
     Scanner sc = new Scanner(System.in);
     System.out.println("ENTER STRING : ");
     String str = sc.nextLine();
     sc.close();
     for(int i = str.length() -1 ;i>=0;i--){
            System.out.print(str.charAt(i));  
     }
    }
}
