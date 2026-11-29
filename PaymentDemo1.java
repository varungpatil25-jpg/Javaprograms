
public class PaymentDemo1 {
    static class Payment {
        void pay(double amount) {
            System.out.println("Payment: " + amount);
        }
    }

    static class CardPayment extends Payment {
        @Override
        void pay(double amount) {
            System.out.println("Payment failed by Card: " + amount);
        }
    }

    static class UpiPayment extends Payment {
        @Override
        void pay(double amount) {
            System.out.println("Payment failed by UPI: " + amount);
        }
    }

    public static void main(String[] args) {
        Payment payment;

        payment = new CardPayment();
        payment.pay(1500);

        payment = new UpiPayment();
        payment.pay(2000);
    }
}
