public class CashPay extends Payment {
    @Override
    public void pay(double amount) {
        System.out.println("Paid Rs." + amount + " in Cash.");
    }
}
