public class ex3d5multi {
    public static void main(String[] args) {
        dog obj = new dog();
        obj.display();
        obj.breath();
    }

}

class Livinthing{
    void breath(){
        System.out.println("breaths");
    }
}
class Animal extends Livinthing{
   
    void display()
    {
        System.out.println("eaats");
    }
   


}
class dog extends Animal{
   
    {
        System.out.println("barks");
    }

}
