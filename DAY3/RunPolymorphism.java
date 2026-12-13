package DAY3;

class Dog{ //parent class
    void bark(){
        System.out.println("Bow Bow");
    }
}
class Cat extends Dog{ //child class
    void bark(){
        System.out.println("Meow Meow");
    }
}
class Crow extends Cat{ //child class
    void chirp(){
        System.out.println("Caw Caw");
    }
}
public class RunPolymorphism {
    public static void main(String args[]){
        Cat c1 = new Cat();
        c1.bark();  //calls the func from child class as we created its object
        Dog d1 = new Dog();
        d1.bark();
        Crow c = new Crow();
        c.chirp();
    }
    
}
