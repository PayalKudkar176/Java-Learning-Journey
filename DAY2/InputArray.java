package DAY2;
import java.util.Scanner;
public class InputArray {
   public static void main(String args[]){
   Scanner sc = new Scanner(System.in);
   
   int arr[] = new int[5];
   
   System.out.println("ENTER 5 ELEMENTS : ");
   sc.close();
   for(int j = 0; j < arr.length ; j++){
    arr[j] = sc.nextInt();
  
    System.out.println("Elements are : ");
     for(int i = 0 ; i < arr.length ; i++){
            System.out.println(arr[i]);
        }
   }
  } 
}
