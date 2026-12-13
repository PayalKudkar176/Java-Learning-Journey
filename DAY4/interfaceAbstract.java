package DAY4;
interface Parent{
    void property();
}
interface Child{
    void care();
}
class GrandChild implements Parent, Child{
    public void property(){
        System.out.println("I have property");
    }
    public void care(){
        System.out.println("I take care of my parents");
    }
}
public class interfaceAbstract {
    public static void main(String args[]){
        GrandChild g = new GrandChild();
        g.property();
        g.care();
    }
}
