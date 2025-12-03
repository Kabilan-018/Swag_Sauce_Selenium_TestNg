package POM_files;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class Driver_Class {
	
	WebDriver dr;
	static String url;
	
	public Driver_Class(String url) {
		this.url = url;
	}

	public  WebDriver launch_browser() {
		dr = new EdgeDriver();
		dr.get(url);
		dr.manage().window().maximize();
		return dr;
		
	}
	
}
