package com.testNG.testcases;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class LoginPageTest {
@DataProvider()
public Object[][] getData(){
	return new Object[][] {
		{"user_id","user1"},
		{"password","pass@123"}
	};
}
	@Test(dataProvider = "getData")
	public void  GetUserCredsT1(String user, String pass)
	{
		System.out.println("This is a Demo Login Page Test T1");
		System.out.println(Thread.currentThread().getName()+" Thread is running");
		System.out.println("User1:"+user+ "Pass1:"+ pass);
	}
	@Test
	public void  GetUserCredsT2()
	{
		System.out.println("This is a Demo Login Page Test T2");
		System.out.println(Thread.currentThread().getName()+" Thread is running");
	}
	@Test
	public void  GetUserCredsT3()
	{
		System.out.println("This is a Demo Login Page Test T3");
		System.out.println(Thread.currentThread().getName()+" Thread is running");
	}
	@Test
	public void  GetUserCredsT4()
	{
		System.out.println("This is a Demo Login Page Test T4");
		System.out.println(Thread.currentThread().getName()+" Thread is running");
	}

}
