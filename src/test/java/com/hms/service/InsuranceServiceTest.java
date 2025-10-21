package com.hms.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class InsuranceServiceTest {

    private InsuranceService service;

    @BeforeEach
    void setUp() {
        service = new InsuranceService();
    }

    @Test @Tag("fast")
    void testGoldPlan() { assertEquals(90.0, service.getCoverageRate("gold")); }

    @Test @Tag("fast")
    void testSilverPlan() { assertEquals(70.0, service.getCoverageRate("silver")); }

    @Test @Tag("fast")
    void testBronzePlan() { assertEquals(50.0, service.getCoverageRate("bronze")); }

    @Test @Tag("fast")
    void testNonePlan() { assertEquals(0.0, service.getCoverageRate("none")); }

    @Test @Tag("fast")
    void testUnknownPlan() { assertEquals(0.0, service.getCoverageRate("diamond")); }

    @Test @Tag("fast")
    void testNullPlan() { assertEquals(0.0, service.getCoverageRate(null)); }

    @Test @Tag("fast")
    void testCaseInsensitive() { assertEquals(90.0, service.getCoverageRate("GoLd")); }

    @Test @Tag("fast")
    void testTrimmedInput() { assertEquals(70.0, service.getCoverageRate("  silver  ")); }

    @Test @Tag("fast")
    void testEmptyString() { assertEquals(0.0, service.getCoverageRate("")); }

    @Test @Tag("fast")
    void testValidPolicyLettersAndNumbers() { assertTrue(service.validatePolicyNumber("ABC123")); }

    @Test @Tag("fast")
    void testValidMaxLength() { assertTrue(service.validatePolicyNumber("ABCD12345678")); }

    @Test @Tag("fast")
    void testTooShortPolicyNumber() { assertFalse(service.validatePolicyNumber("ABC12")); }

    @Test @Tag("fast")
    void testTooLongPolicyNumber() { assertFalse(service.validatePolicyNumber("ABCDEFGHIJKL123")); }

    @Test @Tag("fast")
    void testPolicyWithSpecialCharacters() { assertFalse(service.validatePolicyNumber("AB#123")); }

    @Test @Tag("fast")
    void testPolicyWithSpace() { assertFalse(service.validatePolicyNumber("AB 1234")); }

    @Test @Tag("fast")
    void testNullPolicyNumber() { assertFalse(service.validatePolicyNumber(null)); }

    @Test @Tag("fast")
    void testOnlyLetters() { assertTrue(service.validatePolicyNumber("ABCDEFG")); }

    @Test @Tag("fast")
    void testOnlyNumbers() { assertTrue(service.validatePolicyNumber("1234567")); }

    @Test @Tag("fast")
    void testEmptyStringPolicyNumber() { assertFalse(service.validatePolicyNumber("")); }
}