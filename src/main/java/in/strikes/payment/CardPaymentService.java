package in.strikes.payment;

public class CardPaymentService implements PaymentService {
    @Override
    public void pay() {
        System.out.println("paying by card");
    }
}
