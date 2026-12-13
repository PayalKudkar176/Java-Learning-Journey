package DAY2;
public class array {
    public static void main(String args[]){
        //multiple elements,same data type stored ,fixed size,indexing start from zero,array is object,access ele by index
    //one dimensional array
        int marks[] = { 20,30,40};
        System.out.println(marks[2]);
    //TRAVERSE OF ARRAY
        for(int i = 0 ; i < marks.length ; i++){
            System.out.println(marks[i]);
        }
    //Two dimensional array [FR][FC]
        int arr [][] = {{10,20,30},{40,50,60},{70,80,90}};
        System.out.println(arr[1][2]);
    }
}
