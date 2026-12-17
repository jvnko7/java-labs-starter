package edu.course.lab03;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PreparatoryTest {
    @Test
    void noDiscountReturnsPrice() {
        PriceCalculator calc = new PriceCalculator(new NoDiscount());
        assertEquals(100.0, calc.calculate(100.0), 1e-9);
    }

    @Test
    void percentDiscount20Gives80() {
        PriceCalculator calc = new PriceCalculator(new PercentDiscount(20));
        assertEquals(80.0, calc.calculate(100.0), 1e-9);
    }

    @Test
    void policyCanBeReplaced() {
        PriceCalculator calc = new PriceCalculator(new NoDiscount());
        assertEquals(100.0, calc.calculate(100.0), 1e-9);

        calc = new PriceCalculator(new PercentDiscount(10));
        assertEquals(90.0, calc.calculate(100.0), 1e-9);
    }
}
