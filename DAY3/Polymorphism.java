package DAY3;
class Hello{
    void func(int num){
     System.out.println(num);
    }
    void func(int num , String name){
        System.out.println(num +" "+ name);
    }
}

public class Polymorphism {
    public static void main(String args[]){
        Hello h1 = new Hello();
        h1.func(20,"payal");
    }
}
