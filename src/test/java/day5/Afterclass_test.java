package day5;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeTest;


public class Afterclass_test {
	@AfterTest()
	
		
		public  void m4()
		{
			System.out.println("This is after class");
		


}


@BeforeTest()

	
	public  void m11()
	{
		System.out.println("This is After class");
	}

@AfterClass()

	
	public  void m6()
	{
		System.out.println("This is after class");
	}
@BeforeClass()
public void m7()
{
	System.out.println("This is before class");
}
}

	

