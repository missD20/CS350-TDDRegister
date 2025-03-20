package edu.odu.cs.cs350.tdd;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;

public class TestRegister {

    @Test
    public void testPaymentWithSufficientTillFunds() {
        CashRegister register = new CashRegister();
        register.addToTill(new Money(100, 0));
        register.charge(new Money(5, 95));
        register.charge(new Money(1, 0));
        
        Money change = register.payment(new Money(10, 0));
        
        assertEquals(new Money(3, 05), change);
        assertEquals(new Money(106, 95), register.getAmountInTill());
        assertEquals(new Money(0, 0), register.getTotalCharge());
    }
}