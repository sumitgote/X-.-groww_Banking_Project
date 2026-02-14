package ListenersClasses;

import org.testng.ITestResult;

public class ListenerClass {
	
	 public void onTestStart(ITestResult result) {
   	  System.out.println(result.getName() + "Test Start");
   	 }

	  
     public void onTestSuccess(ITestResult result) {
	    System.out.println(result.getName() + " Test Pass ");
	  }

	 
     public void onTestFailure(ITestResult result) {
	    System.out.println(result.getName() + " Test Failed");
	  }

	
	   
     public void onTestSkipped(ITestResult result) {
	   System.out.println(result.getName() + "Test Skipped");
	  }

	
}
