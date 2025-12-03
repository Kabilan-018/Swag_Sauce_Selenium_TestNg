package POM_files;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Launch_Login_POM {
	
	static WebDriver dr;

	public Launch_Login_POM(WebDriver dr) {
		this.dr = dr;
		PageFactory.initElements(dr, this);
	}
	
	@FindBy(xpath = "//input[@id=\"user-name\"]")
	WebElement username;
	
	@FindBy(xpath = "//input[@id=\"password\"]")
	WebElement password;
	
	@FindBy(xpath = "//input[@id=\"login-button\"]")
	WebElement loginBtn;
	
	public void input_username(String name) {
		username.sendKeys(name);
	}
	
	public void input_password(String pass) {
		password.sendKeys(pass);
	}
	
	public void clickBtn() {
		loginBtn.click();
	}
	
	

}
