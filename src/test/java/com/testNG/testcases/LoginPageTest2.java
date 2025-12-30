package com.testNG.testcases;

import org.testng.annotations.Ignore;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;



public class LoginPageTest2 {
	
	@Parameters("Browser")
	@Test
	public void  GetUserCredsTest2T2(String browserName)
	{
		if(browserName.equalsIgnoreCase("Chrome"))
		{
			System.out.println("Chrome");
			System.out.println(Thread.currentThread().getName()+" Chrome Thread is running");
		}else if(browserName.equalsIgnoreCase("Firefox"))
		{
			System.out.println("Firefox");
			System.out.println(Thread.currentThread().getName()+" Firefox Thread is running");
		}
	}
	
	@Ignore
	public void ignoreTestCase()
	{
		System.out.println("This Test Case is being ignored");
	}
	
}
