package Test_Class;

import org.testng.annotations.Test;

import POM_files.Add_to_cart_POM;
import POM_files.Driver_Class;
import POM_files.Launch_Login_POM;
import POM_files.Product_Page_POM;

import static org.testng.Assert.assertEquals;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;



public class Test_case1 {
	
	
	 WebDriver dr;
	 Driver_Class driver;
	 Launch_Login_POM login;
	 Product_Page_POM product;
	 Add_to_cart_POM cart;
	
	
	  @BeforeClass
	  public void start() throws IOException {
//		  System.out.println("hello");
		  driver = new Driver_Class("https://www.saucedemo.com");
		  
		  dr = driver.launch_browser();
		  login = new Launch_Login_POM(dr);
		  product = new Product_Page_POM(dr);
		  cart = new Add_to_cart_POM(dr); 
		  
		  login.input_username(Driver_Class.Excel_Data(1, 0));
		  login.input_password(Driver_Class.Excel_Data(1, 1));
		  login.clickBtn();
	  }
		
	  @Test(priority = 1)
	  public void Validate_MainPage_Tile() { 
		  assertEquals("Swag Labs",dr.getTitle());
	  }
	  
	  @Test(priority = 2)
	  public void Validate_LoginPage(){
		  assertEquals("Products", dr.findElement(By.xpath("//span[@class='title']")).getText()); 
	  }
	  
	  @Test(priority = 3)
	  public void Product_page_Operations() throws InterruptedException {
		  Thread.sleep(2000);
		  product.Select_dropdown();
		  product.Select_option();
		  String pagename = product.Validate_ProductPage();
		  System.out.println(pagename);
		  assertEquals("Products", pagename);  // Add to cart number to change
	  }
	 
	  @Test(priority = 4)
	  public void Cart_Page_Func() {
		  product.ClickBtn();
		  cart.CheckOut_Button();
		  cart.setFirst_name("Standard");
		  cart.setLast_name("Sauce");
		  cart.setZipCode("600393");
		  cart.setContinueBtn();
		  cart.setFinishBtn();
		  assertEquals("Thank you for your order!",cart.Successful_Order());
	  }
	  
	 
	  @AfterClass
	  public void afterclass() {
		  dr.quit();
	  }

}
