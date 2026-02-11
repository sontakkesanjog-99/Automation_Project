package com.tka.TestNG;

import org.testng.annotations.Test;

//priority attributes (1)
public class Attributes {
	@Test(priority = 1, groups = "s")
	void register() {
		System.out.println("Rigster Page");
	}
	@Test(priority = 2, dependsOnMethods = "register", groups = "s")
	void login() {
		System.out.println("Login Page");
	}
	@Test(priority = 3, groups = "M", invocationCount = 3, timeOut = 500)
	void enterloginid() {
		System.out.println("Enter Login Id");
	}
	@Test(priority = 4, groups = "M")
	void Enterpassword() {
		System.out.println("Enter Password");
	}
	@Test(priority = 5, groups = "s", alwaysRun = true)
	void home() {
		System.out.println("Home page");
	}

	// group attributes (2)
	@Test(groups = "s")
	void register1() {
		System.out.println("Rigster Page");
	}
	@Test(groups = "s")
	void login1() {
		System.out.println("Login Page");
	}
	@Test(groups = "M")
	void enterloginid1() {
		System.out.println("Enter Login Id");
	}
	@Test(groups = "M")
	void Enterpassword1() {
		System.out.println("Enter Password");
	}
	@Test(groups = "s")
	void home1() {
		System.out.println("Home page");
	}

	// dependsuponmethods attributes (3)
	@Test
	void register2() {
		System.out.println("Rigster Page");
	}
	@Test(dependsOnMethods = "register")
	void login2() {
		System.out.println("Login Page");
	}
	@Test
	void enterloginid2() {
		System.out.println("Enter Login Id");
	}
	@Test
	void Enterpassword2() {
		System.out.println("Enter Password");
	}
	@Test
	void home2() {
		System.out.println("Home page");
	}

//timeout attributes (4)
	@Test
	void register3() {
		System.out.println("Rigster Page");
	}
	@Test
	void login3() {
		System.out.println("Login Page");
	}
	@Test(timeOut = 500)
	void enterloginid3() {
		System.out.println("Enter Login Id");
	}
	@Test
	void Enterpassword3() {
		System.out.println("Enter Password");
	}
	@Test
	void home3() {
		System.out.println("Home page");
	}

	// alwayesrun attributes(5)
	@Test
	void register4() {
		System.out.println("Rigster Page");
	}
	@Test
	void login4() {
		System.out.println("Login Page");
	}
	@Test
	void enterloginid4() {
		System.out.println("Enter Login Id");
	}
	@Test
	void Enterpassword4() {
		System.out.println("Enter Password");
	}
	@Test(alwaysRun = true)
	void home4() {
		System.out.println("Home page");
	}

	// invocation attributes(6)
	@Test
	void register5() {
		System.out.println("Rigster Page");
	}
	@Test
	void login5() {
		System.out.println("Login Page");
	}
	@Test(invocationCount = 3)
	void enterloginid5() {
		System.out.println("Enter Login Id");
	}
	@Test
	void Enterpassword5() {
		System.out.println("Enter Password");
	}
	@Test
	void home5() {
		System.out.println("Home page");
	}

	// enable attributes (7)
	@Test(enabled = true)
	void register6() {
		System.out.println("Rigster Page");
	}
	@Test
	void login6() {
		System.out.println("Login Page");
	}
	@Test
	void enterloginid6() {
		System.out.println("Enter Login Id");
	}
	@Test
	void Enterpassword6() {
		System.out.println("Enter Password");
	}
	@Test
	void home6() {
		System.out.println("Home page");
	}
}
