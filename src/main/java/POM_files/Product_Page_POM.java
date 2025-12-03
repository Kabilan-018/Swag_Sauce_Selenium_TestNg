package POM_files;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Product_Page_POM {
	
	static WebDriver dr;

	public Product_Page_POM(WebDriver dr) {
		this.dr = dr;
		PageFactory.initElements(dr, this);
	}
	
	@FindBy(className = "product_sort_container")
	WebElement dropdown;
	
	@FindBy(xpath = "//select[@class=\"product_sort_container\"]/option[2]")
	WebElement option;
	
	@FindBy(xpath = "//div[@id=\"shopping_cart_container\"]")
	WebElement CartBtn;
	
	public void Select_dropdown() {
		dropdown.click();
	}
	
	public void Select_option() {
		option.click();
	}
	
	public void ClickBtn() {
		CartBtn.click();
	}
	
	public String Validate_ProductPage() {
		String PageName = dr.findElement(By.xpath("//span[@class='title']")).getText();
		return PageName;
	}
}
