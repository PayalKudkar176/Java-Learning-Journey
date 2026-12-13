package DAY5;
// Error - resolve 
// Exception - handle , 2 types : checked and unchecked
//1. Write a Java program to handle division by zero using try-catch.

public class ExceptionHandling {
    public static void main(String args[]){

        try{
         int a = 10;
         int b = 0;
         System.out.println(a/b);
        }catch(Exception e){
          System.out.println("You cannot divide by zero.");
        }
        finally{
            System.out.println("REMEMBER : Any number cannot divide by zero.");
        }
    } 
}
