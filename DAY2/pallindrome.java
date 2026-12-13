package DAY2;
import java.util.Scanner;
public class pallindrome {
    public static void main(String args[]){
     Scanner sc = new Scanner(System.in);
     System.out.println("ENTER NUM : ");
     int num = sc.nextInt();
     sc.close();
     int temp = num;
     int reverse = 0;

     while(num>0){
        reverse = reverse*10+num%10;
        num = num / 10;
     }
     if(temp==reverse)
        System.out.println("PALLINDROME");
    else
        System.out.println("NOT PALLINDROME");
    }
}
