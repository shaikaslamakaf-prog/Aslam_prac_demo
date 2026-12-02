package assesment;

import org.testng.annotations.Test;

public class test1 {
	
	@Test(priority = 1)
	public void m1()
	{
		System.out.println("printing m1");
	}
	@Test(priority = -1)
	public void m2()
	{
		System.out.println("printing m2");
	}
	@Test(priority = 0)
	public void m3()
	{
		System.out.println("printing m3");
	}
	@Test
	public void m4()
	{
		System.out.println("printing m4");
	}

}
