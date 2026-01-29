package pack1;

import org.testng.annotations.*;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.AfterTest;
public class PrePostAnnotations {
  @BeforeTest
  
  public void BeforeTest()
  {
	  System.out.println("This will execute before the Test");
  }
@AfterTest
  
  public void AfterTest()
  {
	  System.out.println("This will execute after the Test");
  }

@BeforeClass
public void BeforeClass() {
	System.out.println("Before Class");
}
@AfterClass
public void AfterClass() {
	System.out.println("After Class");
}


@BeforeMethod
public void BeforeMethod() {
	System.out.println("Before Method");
}
@AfterMethod
public void AfterMethod() {
	System.out.println("After method");
}

@BeforeSuite
public void BeforeSuite() {
	System.out.println("before suite");
}
@AfterSuite
public void AfterSuite() {
	System.out.println("after suite");
}
}
