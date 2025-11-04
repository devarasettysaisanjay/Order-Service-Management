package com.example.orderprocessmanagement.Constants;

import java.util.Arrays;
import java.util.List;

public class Constants {
	
	public static final String PENDING="PENDING";
	public static final String PROCESSING="PROCESSING";
	public static final String CANCELLED="CANCELLED";
	public static final List<String> STATUS_LIST=Arrays.asList("PENDING","PROCESSING","SHIPPED", 
			"DELIVERED","CANCELLED");


}
