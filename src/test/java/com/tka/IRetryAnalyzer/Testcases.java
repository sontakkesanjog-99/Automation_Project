package com.tka.IRetryAnalyzer;

import org.testng.Assert;
import org.testng.annotations.Test;

public class Testcases {
	@Test(retryAnalyzer = Retry.class)
	void testcase1() {
		Assert.assertEquals(2, 4);
	}

	@Test
	void testcase2() {
		Assert.assertEquals(2, 4);
	}

	@Test
	void testcase3() {
		Assert.assertEquals(4, 4);
	}

	@Test
	void testcase4() {
		Assert.assertEquals(3, 4);
	}

	@Test
	void testcase5() {
		Assert.assertEquals(3, 4);
	}

	@Test
	void testcase6() {
		Assert.assertEquals(5, 5);
	}

	@Test
	void testcase7() {
		Assert.assertEquals(4, 4);
	}

	@Test
	void testcase8() {
		Assert.assertEquals(4, 4);
	}

}
