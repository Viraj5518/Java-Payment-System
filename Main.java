package Paymentt;

public class Main
{
    public static void main(String[] args)
    {
        Payment p;

        p = new UPIPayment();
        p.pay(500);

        System.out.println();

        p = new CreditCardPayment();
        p.pay(1000);

        System.out.println();

        p = new DebitCardPayment();
        p.pay(750);
    }
}