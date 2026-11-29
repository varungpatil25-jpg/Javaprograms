public class ex2d5inhertance2 {
     public static void main(String[] args) {
        
        derived obj = new derived();
        obj.fun();
        int res = obj.num2;

        base obj2 = new base();
        int res2 = obj2.num2;
    
    }
}
class base{
    int num =10;
    protected  int num2 =20;
    void display()
    {
        System.out.println("inside display1");
    }
    void fun()
    {
        System.out.println("inside fun");
    }


}
class derived extends base{
     int num3 =10;
    int num4 =20;
    void display2()
    {
        System.out.println("inside display1");
    }
    void fun2()
    {
        System.out.println("inside fun n");
    }

}
