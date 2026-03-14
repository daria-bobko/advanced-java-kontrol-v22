import domain.Email;
import domain.Money;
import domain.Order;
import domain.OrderItem;
import exceptions.ValidationException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import payments.CardPayment;
import payments.PaymentMethod;
import service.OrderProcessorTemplate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class TestfotOrderProcessor {

}