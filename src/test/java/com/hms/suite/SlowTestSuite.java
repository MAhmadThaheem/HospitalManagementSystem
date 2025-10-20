package com.hms.suite;

import org.junit.platform.suite.api.IncludeTags;
import org.junit.platform.suite.api.SelectClasses;
import org.junit.platform.suite.api.Suite;

import com.hms.service.BillingServiceTest;
import com.hms.service.PaymentServiceDataDrivenTest;
import com.hms.service.PaymentServiceTest;

@Suite
@SelectClasses({
	BillingServiceTest.class,
	PaymentServiceTest.class,
    PaymentServiceDataDrivenTest.class
})
@IncludeTags("slow")
public class SlowTestSuite { }
