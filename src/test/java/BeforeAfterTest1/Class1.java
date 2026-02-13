package BeforeAfterTest1;

import org.testng.annotations.AfterTest;
import org.testng.annotations.Test;

public class Class1 {
	@AfterTest  //This is executed after every test module in testing.xml file
	public void ClassBefore1()  
	{
		System.out.println("This is executed after every test module1 in testing.xml file");
	}
	
	@Test  //This is called testNG annotation and will declare without main method
	public void ClassOne()  //Test1
	{
		System.out.println("This is BeforeAfter test1 of class one");
	}
}
