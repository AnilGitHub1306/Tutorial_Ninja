package com.TutorialsNinja.TestPackage;

import org.testng.annotations.Test;

public class TC2 {
	@Test(dependsOnMethods= {"com.TutorialsNinja.TestPackage.TC1.method5"})
	public void method1() {
		System.out.println("TC2method1");
	}

//	@Test(priority=4)
//	public void method2() {
//		System.out.println("TC2method2");
//	}
//
//	@Test(priority=3)
//	public void method3() {
//		System.out.println("TC2method3");
//	}
//
//	@Test(priority=2)
//	public void method4() {
//		System.out.println("TC2method4");
//	}
//
//	@Test(priority=1)
//	public void method5() {
//		System.out.println("TC2method5");
//	}
}
