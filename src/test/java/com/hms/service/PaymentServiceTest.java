package com.hms.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.TestMethodOrder;
import org.junit.jupiter.api.Order;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicInteger;

import static org.junit.jupiter.api.Assertions.*;


@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class PaymentServiceTest {

    private PaymentService paymentService;

    @BeforeEach
    void setUp() {
        paymentService = new PaymentService();
    }

    @Test
    @Tag("slow")
    @Order(1)
    void testAcceptPayment_PositiveAmount() {
        paymentService.acceptPayment(100.0);
        assertEquals(100.0, paymentService.getCollectedAmount(), 0.001);
    }

    @Test
    @Tag("slow")
    @Order(2)
    void testAcceptPayment_MultipleTimes() {
        paymentService.acceptPayment(50.0);
        paymentService.acceptPayment(75.5);
        assertEquals(125.5, paymentService.getCollectedAmount(), 0.001);
    }

    @Test
    @Tag("slow")
    @Order(3)
    void testAcceptPayment_ZeroAmount_Throws() {
        assertThrows(IllegalArgumentException.class, () -> paymentService.acceptPayment(0.0));
    }

    @Test
    @Tag("slow")
    @Order(4)
    void testAcceptPayment_NegativeAmount_Throws() {
        assertThrows(IllegalArgumentException.class, () -> paymentService.acceptPayment(-10.0));
    }

    @Test
    @Tag("slow")
    @Order(5)
    void testRefund_ValidAmount() {
        paymentService.acceptPayment(200.0);
        double refunded = paymentService.refund(50.0);
        assertEquals(50.0, refunded, 0.001);
        assertEquals(150.0, paymentService.getCollectedAmount(), 0.001);
    }

    @Test
    @Tag("slow")
    @Order(6)
    void testRefund_FullAmount() {
        paymentService.acceptPayment(100.0);
        paymentService.refund(100.0);
        assertEquals(0.0, paymentService.getCollectedAmount(), 0.001);
    }

    @Test
    @Order(7)
    void testRefund_ExceedsCollected_Throws() {
        paymentService.acceptPayment(50.0);
        assertThrows(IllegalArgumentException.class, () -> paymentService.refund(100.0));
    }

    @Test
    @Tag("fast")
    @Order(8)
    void testRefund_ZeroAmount_Throws() {
        paymentService.acceptPayment(50.0);
        assertThrows(IllegalArgumentException.class, () -> paymentService.refund(0.0));
    }

    @Test
    @Tag("fast")
    @Order(9)
    void testRefund_NegativeAmount_Throws() {
        paymentService.acceptPayment(50.0);
        assertThrows(IllegalArgumentException.class, () -> paymentService.refund(-10.0));
    }

    @Test
    @Tag("fast")
    @Order(10)
    void testAcceptPayment_RoundingPrecision() {
        paymentService.acceptPayment(100.005);
        assertEquals(100.0, paymentService.getCollectedAmount(), 0.001);
    }

    @Test
    @Tag("fast")
    @Order(11)
    void testThreadSafety_UnderConcurrentAccess() throws InterruptedException {
        int threads = 20;
        CountDownLatch latch = new CountDownLatch(threads);
        AtomicInteger failures = new AtomicInteger(0);

        Runnable task = () -> {
            try {
                paymentService.acceptPayment(10.0);
            } catch (Exception e) {
                failures.incrementAndGet();
            } finally {
                latch.countDown();
            }
        };

        for (int i = 0; i < threads; i++) new Thread(task).start();
        latch.await();

        assertEquals(0, failures.get());
        assertEquals(200.0, paymentService.getCollectedAmount(), 0.001);
    }
}
