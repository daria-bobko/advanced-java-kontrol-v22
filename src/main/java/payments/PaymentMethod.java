package payments;

import domain.Money;
import exceptions.PaymentException;

public interface PaymentMethod {

    void pay(Money amount) throws PaymentException;

}