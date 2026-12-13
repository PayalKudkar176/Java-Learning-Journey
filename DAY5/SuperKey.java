package DAY5;

class Animal{
    public void animalSound(){
        System.out.println("The animal makes a sound.");
    }
}

class Dog extends Animal{
    public void animalSound(){
        super.animalSound(); // Call the parent class method
        System.out.println("The dog barks.");
    }
}

public class SuperKey {
    public static void main(String[] args) {
        Dog myDog = new Dog();
        myDog.animalSound();
    } 
}
