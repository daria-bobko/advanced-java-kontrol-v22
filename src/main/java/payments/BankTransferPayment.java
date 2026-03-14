package payments;

import domain.Money;

public class BankTransferPayment implements PaymentMethod {

    @Override
    public void pay(Money amount) {
        double fee = amount.getAmount() * 0.025;
        System.out.println("Bank transfer with fee: " + fee);
    }
}