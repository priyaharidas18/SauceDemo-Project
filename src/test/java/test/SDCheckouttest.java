package test;

import org.testng.annotations.Test;

import base.SDBaseclass;

public class SDCheckouttest extends SDBaseclass {
	@Test
	public void test() {
		//test=extent.createTest("ValidHomeTest");

		sdcheckout.CheckoutTextDisplay();
		sdcheckout.inputValues();
		sdcheckout.continueBtn();
		sdcheckout.finishClick();
	}

}
