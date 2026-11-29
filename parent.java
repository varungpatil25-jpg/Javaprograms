class Parent {
    private String name;

    // Parameterized constructor
    public Parent(String name) {
        this.name = name;
    }

    public void display() {
        System.out.println("Name: " + name);
    }
}

class Child extends Parent {
    private int age;

    public Child(String name, int age) {
        super(name);
        this.age = age;
    }

    @Override
    public void display() {
        super.display();
        System.out.println("Age: " + age);
    }

    public static void main(String[] args) {
        Child child = new Child("varun",  20);
        child.display();
    }
}
