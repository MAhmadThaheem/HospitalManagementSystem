package com.hms.service;

import com.hms.model.Appointment;
import com.hms.model.Doctor;
import com.hms.model.Medicine;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.junit.jupiter.api.MethodOrderer;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.Collections;

import static org.junit.jupiter.api.Assertions.*;


@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class BillingServiceTest {

    private BillingService billingService;
    private Doctor doctor;

    @BeforeEach
    void setUp() {
        billingService = new BillingService();
        doctor = new Doctor(1, "Dr. Smith", "Cardiology", 100.0);
    }

    @Test
    @Tag("slow")
    @Order(1)
    void testCalculateSubTotal_WithMedicinesAndAppointments() {
        Medicine m1 = new Medicine("Panadol", 10.0, 5, LocalDate.now().plusDays(5));
        Medicine m2 = new Medicine("Brufen", 20.0, 2, LocalDate.now().plusDays(10));
        LocalDateTime start = LocalDateTime.now();
        Appointment a1 = new Appointment(null, doctor, start, start.plusHours(1));

        double result = billingService.calculateSubTotal(
                Arrays.asList(m1, m2), Collections.singletonList(a1));

        assertEquals(190.0, result, 0.001);
    }

    @Test
    @Tag("slow")
    @Order(2)
    void testCalculateSubTotal_OnlyMedicines() {
        Medicine m = new Medicine("Panadol", 10.0, 3, LocalDate.now().plusDays(1));
        double result = billingService.calculateSubTotal(Collections.singletonList(m), null);
        assertEquals(30.0, result, 0.001);
    }

    @Test
    @Tag("slow")
    @Order(3)
    void testCalculateSubTotal_ExpiredMedicine_ThrowsException() {
        Medicine expired = new Medicine("OldMed", 10.0, 2, LocalDate.now().minusDays(1));
        assertThrows(IllegalArgumentException.class, () ->
                billingService.calculateSubTotal(Collections.singletonList(expired), null));
    }

    @Test
    @Tag("slow")
    @Order(4)
    void testApplyInsurance_ValidCoverage() {
        double result = billingService.applyInsurance(1000.0, 20.0);
        assertEquals(800.0, result, 0.001);
    }

    @Test
    @Tag("slow")
    @Order(5)
    void testApplyInsurance_InvalidCoverage_ThrowsException() {
        assertThrows(IllegalArgumentException.class, () ->
                billingService.applyInsurance(1000, 150));
    }

    @Test
    @Tag("slow")
    @Order(6)
    void testApplyTax_ValidTax() {
        double result = billingService.applyTax(1000.0, 10.0);
        assertEquals(1100.0, result, 0.001);
    }

    @Test
    @Tag("slow")
    @Order(7)
    void testApplyTax_InvalidTax_ThrowsException() {
        assertThrows(IllegalArgumentException.class, () ->
                billingService.applyTax(1000.0, 30.0));
    }

    @Test
    @Tag("fast")
    @Order(8)
    void testFinalAmount_FullFlow() {
        Medicine med = new Medicine("Panadol", 50.0, 2, LocalDate.now().plusDays(10));
        LocalDateTime start = LocalDateTime.now();
        Appointment appt = new Appointment(null, doctor, start, start.plusHours(2));

        double result = billingService.finalAmount(
                Collections.singletonList(med),
                Collections.singletonList(appt),
                50.0, 10.0);

        assertEquals(165.0, result, 0.001);
    }

    @Test
    @Tag("slow")
    @Order(9)
    void testFinalAmount_NoItems() {
        double result = billingService.finalAmount(null, null, 0, 0);
        assertEquals(0.0, result, 0.001);
    }
}
