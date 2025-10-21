package com.hms.suite;

import org.junit.platform.suite.api.IncludeTags;
import org.junit.platform.suite.api.SelectClasses;
import org.junit.platform.suite.api.Suite;

import com.hms.service.BillingServiceTest;
import com.hms.service.InsuranceServiceTest;

@Suite
@SelectClasses({
	BillingServiceTest.class, 
	InsuranceServiceTest.class
})
@IncludeTags("fast")
public class FastTestSuite { }