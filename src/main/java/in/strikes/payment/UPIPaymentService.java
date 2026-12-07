package in.strikes.payment;

public class UPIPaymentService implements  PaymentService{

    @Override
    public void pay() {
        System.out.println("paying via UPI");
    }
}
