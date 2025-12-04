package Test_Class;


import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import POM_files.Driver_Class;
import POM_files.Launch_Login_POM;
import POM_files.Product_Page_Links_POM;


public class Test_case2 {
	
	 WebDriver dr;
	 Driver_Class driver;
	 Launch_Login_POM login;
	 Product_Page_Links_POM product;
	
	  @BeforeClass
	  public void start() throws IOException {
//		  System.out.println("hello");
		  driver = new Driver_Class("https://www.saucedemo.com");
		  
		  dr = driver.launch_browser();
		  login = new Launch_Login_POM(dr);
		  product = new Product_Page_Links_POM(dr); 
		  
		  login.input_username(Driver_Class.Excel_Data(1, 0));
		  login.input_password(Driver_Class.Excel_Data(1, 1));
		  login.clickBtn();
	  }
	  
	  
	  @Test
	  public void Test1() {
		  List<WebElement> links = product.Extract_AllLinks();
		  
		  for(WebElement ele : links) {
			  if(!ele.isDisplayed())
				  continue;
			  
			  String text = ele.getText();
			  String href = ele.getAttribute("href");
			  
			  if(text != null && !text.isEmpty() && href != null && !href.isEmpty()) {
				  System.out.println(text + "-----------------------" + href);
			  }
		  }
	  }
	  
	  @AfterClass
	  public void afterclass() {
		  dr.quit();
	  }
}
