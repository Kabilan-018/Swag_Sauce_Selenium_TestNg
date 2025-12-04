package POM_files;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Product_Page_Links_POM {
	
	
	static WebDriver dr;

	public Product_Page_Links_POM(WebDriver dr) {
		this.dr = dr;
		PageFactory.initElements(dr, this);
	}
	
	@FindBy(tagName = "a")
	static List<WebElement> list;
	
	public static List<WebElement> Extract_AllLinks() {
		return list;
	}
}
