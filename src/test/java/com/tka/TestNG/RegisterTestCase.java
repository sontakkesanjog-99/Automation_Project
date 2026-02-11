package com.tka.TestNG;

import org.testng.Assert;
import org.testng.SkipException;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
@Listeners(MyListener.class)

public class RegisterTestCase {
	@Test
	void testcase1() {
		Assert.assertEquals(3, 3);
	}
	@Test
	void testcase2() {
		Assert.assertEquals(4, 3);
}
	@Test
	void testcase3() {
		Assert.assertEquals(3, 3);
}
	@Test
	void testcase4() {
		throw new SkipException("");
}

}
