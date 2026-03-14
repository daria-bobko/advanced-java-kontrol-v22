package payments;

import domain.Money;
import exceptions.PaymentException;

public class PayPalPayment implements PaymentMethod {

    @Override
    public void pay(Money amount) throws PaymentException {

        if (amount.getAmount() < 400) {
            throw new PaymentException("PayPal minimum 400");
        }
        System.out.println("Paid with PayPal");
    }
}