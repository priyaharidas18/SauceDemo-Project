package test;

import org.testng.annotations.Test;

import base.SDBaseclass;

public class SDCarttest extends SDBaseclass {
	@Test
	public void test() {
		//test=extent.createTest("ValidHomeTest");


		sdcart.cartTextDisplay();
		sdcart.continueShoppingbtnEnabled();
		sdcart.removeBtnEnabled();
		sdcart.checkOutBtnEnabled();
		sdcart.checkOutClick();
	}

}
