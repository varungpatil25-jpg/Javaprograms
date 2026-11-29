public class overriding {
    
    public static void main(String[] args) {
        Derived obj = new Derived();
        obj.display();
        
    
    }

}
class Base{
    void display(){
        System.out.println("Base class display");
    }
}
class Derived extends Base{
    void display(){
        super.display();
        System.out.println("Derived class display");
    }
}
