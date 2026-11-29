public class ex5d5SuperKeyword {
    public static void main(String[] args){
        Derived obj=new Derived(10,20,30,40);
        obj.display();
    }
}
class Base{
    Base(){
        System.out.println("Base class constructor");
    }
    Base(int x, int y){
        System.out.println("Base class constructor with parameter");
    }
    void display(){
        System.out.println("Display");
    }
}

class Derived extends Base{
    Derived(){
        System.out.println("Derived Default Constructor");
    }
    Derived(int x, int y, int a, int b){
        super(a,b);
        System.out.println("Derived Parameterized Constructor");
    }
    void display(){
        super.display();
        System.out.println("Derived Display");
    }
}