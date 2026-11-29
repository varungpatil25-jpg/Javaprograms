public class ex1day5inheritance {
    public static void main(String[] args) {
        int res =0;
        demo2 obj = new demo2();
        res = obj.num3;
       
    }
}
class demo1{
     int num =10;
     protected int num2 =20;
    void display()
    {
        System.out.println("inside display1");
    }
    void fun()
    {
        System.out.println("inside fun");
    }


}
class demo2{
     int num3 =10;
    int num4 =20;
    void display2()
    {
        System.out.println("inside display1");
    }
    void fun2()
    {
        System.out.println("inside fun");
    }

}