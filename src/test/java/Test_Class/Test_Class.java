package Test_Class;

import org.testng.annotations.Test;

import POM_files.Add_to_cart_POM;
import POM_files.Driver_Class;
import POM_files.Launch_Login_POM;
import POM_files.Product_Page_POM;

import static org.testng.Assert.assertEquals;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;



public class Test_Class {
	
	
	 WebDriver dr;
	 Driver_Class driver;
	 Launch_Login_POM login;
	 Product_Page_POM product;
	 Add_to_cart_POM cart;
	
	
	  @BeforeClass
	  public void start() {
		  System.out.println("hello");
		  driver = new Driver_Class("https://www.saucedemo.com");
		  
		   dr = driver.launch_browser();
		  login = new Launch_Login_POM(dr);
		  product = new Product_Page_POM(dr);
		  cart = new Add_to_cart_POM(dr); 
		  
		  login.input_username("standard_user");
		  login.input_password("secret_sauce");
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
	  public void test1() {
		  product.Select_dropdown();
	  }
	 
	  @Test(priority = 4)
	  public void test2() {
		  product.Select_option();
	  }
	  
	  @Test(priority = 5)
	  public void test3() {
		  String pagename = product.Validate_ProductPage();
		  System.out.println(pagename);
		  assertEquals("Products", pagename);  // Add to cart number to change
	  }
	  
	  
	  @Test(priority = 6)
	  public void test4() {
		  product.ClickBtn();
	  }
	  
	 
	 
	  @Test(priority = 7)
	  public void test5() {
		  cart.CheckOut_Button();
	  }
	  
	  @Test(priority = 8)
	  public void test6() {
		  cart.setFirst_name("Standard");
	  }
	  
	  @Test(priority = 9)
	  public void test7() {
		  cart.setLast_name("Sauce");
	  }
	  
	  @Test(priority = 10)
	  public void test8() {
		  cart.setZipCode("600393");
	  }
	  
	  @Test(priority = 11)
	  public void test9() {
		  cart.setContinueBtn();
	  }
	  
	  @Test(priority = 12)
	  public void test10() {
		  cart.setFinishBtn();
	  }
	  
	  
	  
	  
	  @AfterClass
	  public void afterclass() {
		  
	  }

}
