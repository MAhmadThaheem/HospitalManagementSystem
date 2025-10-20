package com.hms.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;

import static org.junit.jupiter.api.Assertions.*;


public class PaymentServiceDataDrivenTest {

    private PaymentService paymentService;

    @BeforeEach
    void setUp() { paymentService = new PaymentService(); }

    @ParameterizedTest
    @Tag("slow")
    @CsvFileSource(resources = "/acceptPayment_valid.csv", numLinesToSkip = 1)
    void testAcceptPaymentValid(double amount, double expected) {
        paymentService.acceptPayment(amount);
        assertEquals(expected, paymentService.getCollectedAmount(), 0.001);
    }

    @ParameterizedTest
    @Tag("slow")
    @CsvFileSource(resources = "/acceptPayment_invalid.csv", numLinesToSkip = 1)
    void testAcceptPaymentInvalid(double amount) {
        assertThrows(IllegalArgumentException.class, () -> paymentService.acceptPayment(amount));
    }

    @ParameterizedTest
    @CsvFileSource(resources = "/refund_valid.csv", numLinesToSkip = 1)
    void testRefundValid(double initial, double refund, double expectedRemaining) {
        paymentService.acceptPayment(initial);
        paymentService.refund(refund);
        assertEquals(expectedRemaining, paymentService.getCollectedAmount(), 0.001);
    }

    @ParameterizedTest
    @CsvFileSource(resources = "/refund_invalid.csv", numLinesToSkip = 1)
    void testRefundInvalid(double initial, double refund) {
        paymentService.acceptPayment(initial);
        assertThrows(IllegalArgumentException.class, () -> paymentService.refund(refund));
    }
}
