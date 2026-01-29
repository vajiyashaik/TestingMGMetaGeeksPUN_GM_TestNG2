package pack1;

import org.testng.annotations.Test;

import org.testng.annotations.DataProvider;

public class TestScript005_MG02_MG2026 {
  @Test(dataProvider = "dp")
  public void f(Integer EmpId, String EmpNm,Integer EmpAge) {
System.out.println("EmpId:"+" "+EmpId);
System.out.println("EmpNm:"+" "+EmpNm);
System.out.println("EmpAge"+" "+EmpAge);
	  
  }
 @Test(dataProvider="dp")
 public void f1(Integer EmpId, String EmpNm,Integer EmpAge) {
	 System.out.println("2nd");
	 System.out.println("EmpId:"+" "+EmpId);
	 System.out.println("EmpNm:"+" "+EmpNm);
	 System.out.println("EmpAge"+" "+EmpAge);
	 	  
	   }

  @DataProvider
  public Object[][] dp() {
    return new Object[][] {
      new Object[] { 11472, "Shaik",21 },
      new Object[] { 2789, "Vajiiya",23 },
      new Object[] { 11482, "John",25 },
      new Object[] { 2789, "Rahul",27 }
    };
  }
 
  @Test(dataProvider="dp1")
  public void f2(Integer rollNo,String Name,Integer age) {
	  System.out.println(rollNo);
  }
  @DataProvider
  public Object[][]dp1()
  {  
	  return new Object[][] {
		  new Object[] {1,"AAA",12},
		  new Object[] {2,"BBB",13}
	  };
  }
}
