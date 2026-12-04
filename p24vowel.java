public class p24vowel {
    public static void main(String[] args) {
        String text = "Hello, World!";
        for (int i = 0; i < text.length(); i++) {
            char letter = Character.toLowerCase(text.charAt(i));
            if (letter == 'a' || letter == 'e' || letter == 'i' || letter == 'o' || letter == 'u') {
                System.out.println(text.charAt(i));
            }
        }
    }

}
