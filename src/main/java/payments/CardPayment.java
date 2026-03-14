package payments;

import domain.Money;
import exceptions.PaymentException;

public class CardPayment implements PaymentMethod {

    @Override
    public void pay(Money amount) throws PaymentException {
        if (amount.getAmount() > 35000) {
            throw new PaymentException("Card limit exceeded");
        }
        System.out.println("Paid with card: " + amount);
    }
}