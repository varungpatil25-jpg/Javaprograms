public class TypeConversion

 {
    
    public static void main(String[] args) {
        int numbers = 10;
      double number2 = numbers;
      double amount = 99.75;
      double amount4 = 9999.75;
      int amount2 =(int)amount;
      int amount3 = (byte)amount4;
      int score = 10;
      score=score++;

        System.out.println(numbers);
        System.out.println(number2);
        System.out.println(amount);
        System.out.println(amount2);
        System.out.println(amount3);
        System.out.println(score);
    }
}

