package DAY2;
public class SumOfArray {
    public static void main(String args[]){
     
     int arr[] = {10,20,30,40,50};
     int sum = 0;
     int largest = arr[0];
     for(int i = 0;i < arr.length; i++){
        sum = sum + arr[i];
        
     
     if(arr[i] > largest){
        largest = arr[i];
     }  
     }
     System.out.println("SUM = " + sum);
     System.out.println("LARGEST ELE = " + largest);
    
    }
}
