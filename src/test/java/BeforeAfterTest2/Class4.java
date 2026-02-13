package BeforeAfterTest2;

import org.testng.annotations.AfterTest;
import org.testng.annotations.Test;

public class Class4 {
	
	@AfterTest  //This is executed after every test module in testing.xml file
	public void ClassBefore1() 
	{
		System.out.println("This is executed after every test module2 in testing.xml file");
	}
	
	@Test  //This is called testNG annotation and will declare without main method
	public void ClassFour()  //Test4
	{
		System.out.println("This is BeforeAfter test4 of class four");
	}
}
