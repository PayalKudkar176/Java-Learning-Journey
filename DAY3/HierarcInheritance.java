

package DAY3;
class Animal{
    void legs(){
        System.out.println("I have 4 legs.");
    }
}
class Dog extends Animal{ //child class
    void bark(){
        System.out.println("Bow Bow");
    }
}
class Cat extends Animal{ //child class
    void color(){
        System.out.println("White");
    }
}
public class HierarcInheritance{
    public static void main(String args[]){
      Cat c1 = new Cat();
      c1.legs();  
      Dog d1 = new Dog();
      d1.bark();
    }
}