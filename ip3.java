public class ip3 {
    public static void main(String[] args) {
        // Simple menu using switch: choose an operation, then enter two numbers.
        java.util.Scanner input = new java.util.Scanner(System.in);

        System.out.println("1. Addition");
        System.out.println("2. Subtraction");
        System.out.println("3. Multiplication");
        System.out.println("4. Division");
        System.out.print("Choose an option (1-4): ");
        int find = input.nextInt();

        System.out.print("Enter two numbers: ");
        double a = input.nextDouble();
        double b = input.nextDouble();

        switch (find) {
            case 1:
                System.out.println("Result: " + (a + b));
                break;
            case 2:
                System.out.println("Result: " + (a - b));
                break;
            case 3:
                System.out.println("Result: " + (a * b));
                break;
            case 4:
                if (b == 0) {
                    System.out.println("Cannot divide by zero.");
                } else {
                    System.out.println("Result: " + (a / b));
                }
                break;
            default:
                System.out.println("Invalid option.");
                break;
        }

        input.close();
    }
}
