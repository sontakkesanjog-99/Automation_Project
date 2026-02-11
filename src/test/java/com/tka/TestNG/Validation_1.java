package com.tka.TestNG;

import org.testng.Assert;
import org.testng.annotations.Test;

public class Validation_1 {
	@Test
	void test() {
		Assert.assertEquals(4, 4, "missmatch actual result and expected result");
	}
@Test
void test2() {
	Assert.assertFalse(true);
}
@Test
void test3() {
	Assert.assertTrue(true);
}
@Test
void test4() {
	Assert.assertSame(5, 5);
}

}
