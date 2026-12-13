package DAY3;
public class Teacher {
    String name;
    int experience;
    private int salary;

     void display(){
        System.out.println("Name: " + name);
        System.out.println("Experience years : "+ experience);
        
    }
    //setter: used to retrive the val of private var
    public void setSalary(int salary){
        this.salary = salary;
    }
    //getter: used to modify th val of private var
    public int getSalary(){
        return salary;
    }
    
    public static void main(String args[]){
        Teacher t = new Teacher();
        t.name = "PAYAL KUDKAR";
        t.experience = 3;
         t.display();
        t.setSalary(80000);
        System.out.println( t.getSalary());
    } 
    
    
}
