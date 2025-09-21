package Newproject;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Newproject {
WebDriver driver;
	
	@BeforeTest
	public void openurl() {
		WebDriverManager.chromedriver().setup();
		driver=new ChromeDriver();
		driver.get("https://demoqa.com/checkbox");
		driver.manage().window().maximize();
		
	}
	@Test
	public void Doaction() {
		WebElement checkbox=driver.findElement(By.xpath("//li[@id='item-1']/span[contains(text(),'Check Box')]"));
		checkbox.click();
		WebElement arrow=driver.findElement(By.xpath("//*[@class='rct-icon rct-icon-expand-close']"));
		arrow.click();
		JavascriptExecutor js=(JavascriptExecutor)driver;
		List<WebElement>li=driver.findElements(By.xpath("//*[@class='rct-icon rct-icon-expand-close']"));
		for(WebElement li1:li) {
			js.executeScript("arguments[0].scrollIntoView();", li1);
			li1.click();
		}
		List<WebElement>checkboxs=driver.findElements(By.xpath("//span[@class='rct-checkbox']"));
		for(WebElement cb:checkboxs) {
			js.executeScript("arguments[0].scrollIntoView();", cb);
			cb.click();
		}
		
				
	}


}
