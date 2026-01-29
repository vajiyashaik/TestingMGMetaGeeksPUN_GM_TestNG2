package pack1;

import org.testng.annotations.Test;

public class tc02 {
  @Test(groups={"Name"})
  public void f1() {
	  System.out.println("Zebra");
  }
  @Test(groups={"Rename"})
  public void f2() {
	  System.out.println("Apple"); 
  }
  
  @Test(groups={"Hello"})
  public void f4() {
	  System.out.println("Cat");
  }
}
