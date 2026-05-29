package com.qa.practice.constants;

import java.util.Arrays;
import java.util.List;

public class AppConstants {

	public static final String LOGIN_PAGE_TITLE = "Account Login";
	public static final String ACCOUNT_PAGE_TITLE = "My Account";
	public static final String LOGIN_PAGE_FRACTION_URL = "route=account/login";
	public static final String ACCOUNTS_PAGE_FRACTION_URL = "route=account/account";
	public static final List<String> EXPECTED_HEADER_LIST = Arrays.asList("My Account", "My Orders",
			"My Affiliate Account", "Newsletter");
	// OR
	public static final List<String> EXPECTED_HEADER_LIST1 = List.of("My Account",
																	 "My Orders", 
																	 "My Affiliate Account",
																	 "Newsletter");
}
