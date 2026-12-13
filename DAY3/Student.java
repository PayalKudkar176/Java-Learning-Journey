package DAY3;
public class Student {
    String name;
    int marks;
    int rollno;

    void display(){
        System.out.println("Name : " + name);
        System.out.println("MARKS : "+ marks);
        System.out.println("ROLL NUMBER : "+ rollno);
    
    }

    public static void main(String args[]){
        Student s1 = new Student();
        s1.name = "PAYAL";
        s1.marks = 33;
        s1.rollno = 2;
        s1.display();

        Student s2 = new Student();
        s2.name = "SUJATA";
        s2.marks = 18;
        s2.rollno = 4;
        s2.display();
       
        Student s3 = new Student();
        s3.name = "DURGESH";
        s3.marks = 38;
        s3.rollno = 9;
        s3.display();
    }
    }

