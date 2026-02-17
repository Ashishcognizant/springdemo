package com.test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import com.model.Shipment;
import com.util.ShipmentUtil;

public class ShipmentUtilTest {

	private static Shipment shipment1;
	private static Shipment shipment2;
	private static Shipment shipment3;

	@BeforeAll
	//Write the code for testing assertion using JUNIT

	    // Include appropriate annotation
	    public static void setUp() {

			//Create few objects for Shipment class
            shipment1 = new Shipment("TRK001", "Standard", 5.0);
            shipment2 = new Shipment("TRK002", "Express", 10.0);
            shipment3 = new Shipment("TRK003", "Overnight", 8.5);
		    // Fill the code here

	    }

		@Test
		//Add required annotation
	    //Test the validateShipmentType method in ShipmentUtil class when the shipmentType is Standard - Use assertTrue
	    
	    public void test1_ValidateForValidShipmentTypeStandard() {

	        // Fill the code here
	        boolean result = ShipmentUtil.validateShipmentType("Standard");
	        assertTrue(result);

	    }
	    
		@Test
		//Add required annotation
	    //Test the validateShipmentType method in ShipmentUtil class when the shipmentType is Express - Use assertTrue
	   
	    public void test2_ValidateForValidShipmentTypeExpress() {   

	       // Fill the code here
	       boolean result = ShipmentUtil.validateShipmentType("Express");
	       assertTrue(result);

	    }	 	  	      	  	 	      	      	        	 	
	    
		@Test
		//Add required annotation
	    //Test the validateShipmentType method in ShipmentUtil class when the shipmentType is Overnight - Use assertTrue
	    
	    public void test3_ValidateForValidShipmentTypeOvernight() {

	       // Fill the code here
	       boolean result = ShipmentUtil.validateShipmentType("Overnight");
	       assertTrue(result);

	    }

	    @Test
	    //Add required annotation
	    //Test the validateShipmentType method in ShipmentUtil class when the shipmentType is invalid - Use assertFalse

	    public void test4_ValidateForInvalidShipmentType() {

	        // Fill the code here
	        boolean result = ShipmentUtil.validateShipmentType("Premium");
	        assertFalse(result);

	    }

	    @Test
	    //Add required annotation
	    //Test the calculateShippingCost method in ShipmentUtil class when the shipmentType is Standard - Use assertTrue

	    public void test5_CalculateShippingCostForStandard() {

	        // Fill the code here
	        double expectedCost = 50 * 5.0; // 250.0
	        double actualCost = ShipmentUtil.calculateShippingCost("Standard", 5.0);
	        assertTrue(actualCost == expectedCost);

	    }

	    @Test
	    //Add required annotation
	    //Test the calculateShippingCost method in ShipmentUtil class when the shipmentType is Express - Use assertTrue

	    public void test6_CalculateShippingCostForExpress() {

	       // Fill the code here
	       double expectedCost = 100 * 10.0; // 1000.0
	       double actualCost = ShipmentUtil.calculateShippingCost("Express", 10.0);
	       assertTrue(actualCost == expectedCost);

	    }	 	  	      	  	 	      	      	        	 	

		@Test
		//Add required annotation
	    //Test the calculateShippingCost method in ShipmentUtil class when the shipmentType is Overnight - Use assertTrue

	    public void test7_CalculateShippingCostForOvernight() {

	        // Fill the code here
	        double expectedCost = 200 * 8.5; // 1700.0
	        double actualCost = ShipmentUtil.calculateShippingCost("Overnight", 8.5);
	        assertTrue(actualCost == expectedCost);

	    }
        
		@Test
		//Add required annotation
	    //Test the calculateShippingCost method in ShipmentUtil class when the shipmentType is invalid - Use assertFalse

	    public void test8_CalculateShippingCostForInvalidShipmentType() {

	        // Fill the code here
	        double actualCost = ShipmentUtil.calculateShippingCost("Premium", 5.0);
	        assertTrue(actualCost == 0.0);

	    }

}
