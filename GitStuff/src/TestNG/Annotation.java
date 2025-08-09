package TestNG;

import org.testng.annotations.AfterTest;
import org.testng.annotations.Test;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterClass;


public class Annotation {
	
	@BeforeSuite()
	public static void BeforeSuite()
	{
		System.out.println("@BeforeSuite");
	}
	@BeforeTest()
	public static void BeforeTest()
	{
		System.out.println("@BeforeTest");
	}
	@BeforeClass()
	public static void BeforeClass()
	{
		System.out.println("@BeforeClass");
	}
	@BeforeMethod()
	public static void BeforeMethod()
	{
		System.out.println("@BeforeMethod");
	}
	@Test()
	public static void test()
	{
		System.out.println("@Test");
	}
	@AfterMethod()
	public static void AfterMethod()
	{
		System.out.println("@AfterMethod");
	}
	@AfterClass()
	public static void AfterClass()
	{
		System.out.println("@AfterClass");
	}
	@AfterTest()
	public static void Aftertest()
	{
		System.out.println("@AfterTest");
	}
	@AfterSuite()
	public static void AfterSuite()
	{
		System.out.println("@AfterSuite");
	}
	
}
	
