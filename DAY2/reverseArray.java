package DAY2;
public class reverseArray {
    public static void main(String args[]){
        int arr[] = {10,20,30,40,50};
        System.out.println("REVERSE ARRAY : ");
        for(int i = arr.length-1;i>=0;i--){
            System.out.println(arr[i]);
        }
    }
}
