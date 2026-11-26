public class p10tax 
{
    public static void main(String[] args) {
        double iteamPrice=250.00;
        int quantity=3;
        double txRate= 0.18;
        double subtotal= iteamPrice  * quantity;
        double taxamount= subtotal*txRate;
        double finalBill= subtotal+taxamount;
        System.out.println("Subtotal="+subtotal);
        System.out.println("Tax="+taxamount);
        System.out.println("Fine bill="+finalBill);

    }

}
