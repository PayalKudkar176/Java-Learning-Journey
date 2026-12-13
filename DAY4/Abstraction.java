package DAY4;


abstract class Animal{
    abstract void sounds();

    void eat(){
        System.out.println("I eat food."); 
    }
}

class Dog1 extends Animal{
    @Override 
    void sounds(){
        System.out.println("Bow Bow");
    }
}
public class Abstraction{
    public static void main(String args[]){
        Dog1 d = new Dog1();
        d.sounds();
        d.eat();
    }
    
}
