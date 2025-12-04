package POM_files;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Add_to_cart_POM {
	
	static WebDriver dr;

	public Add_to_cart_POM(WebDriver dr) {
		this.dr = dr;
		PageFactory.initElements(dr, this);
	}
	
	
	@FindBy(xpath = "//button[@id='checkout']")
	WebElement CheckOutBtn;
	
	@FindBy(xpath = "//input[@id='first-name']")
	WebElement first_name;
	
	@FindBy(xpath = "//input[@id='last-name']")
	WebElement last_name;
	

	@FindBy(xpath = "//input[@id='postal-code']")
	WebElement ZipCode;
	
	@FindBy(xpath = "//input[@id='continue']")
	WebElement ContinueBtn;
	
	@FindBy(xpath = "//button[@id='finish']")
	WebElement FinishBtn;
	
	
	public void CheckOut_Button() {
		CheckOutBtn.click();
	}
	
	public void setFirst_name(String f_name) {
		first_name.sendKeys(f_name);
	}


	public void setLast_name(String l_name) {
		last_name.sendKeys(l_name);
	}


	public void setZipCode(String Code) {
		ZipCode.sendKeys(Code);;
	}


	public void setContinueBtn() {
		ContinueBtn.click();;
	}


	public void setFinishBtn()  {
		FinishBtn.click();
	}
	
	public String Successful_Order() {
		return dr.findElement(By.xpath("//h2[@class=\"complete-header\"]")).getText();
	}
	
}
