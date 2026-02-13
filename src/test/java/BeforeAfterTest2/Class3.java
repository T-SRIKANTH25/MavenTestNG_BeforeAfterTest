package BeforeAfterTest2;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Class3 {
	
	@BeforeTest  //This is executed before every test module in testing.xml file
	public void ClassBefore1() 
	{
		System.out.println("This is executed before every test module1 in testing.xml file");
	}
	
	@Test  //This is called testNG annotation and will declare without main method
	public void ClassThree()  //Test3
	{
		System.out.println("This is BeforeAfter test3 of class three");
	}
}
