package jattaskt10;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class Question1 {

	public static void main(String[] args) throws InterruptedException {
		
		 WebDriver driver= new ChromeDriver();
		 
		 driver.get("https://jqueryui.com/datepicker/");
		 
		 driver.manage().window().maximize();
		 
		 WebElement frame1= driver.findElement(By.xpath("//iframe[@src='/resources/demos/datepicker/default.html']"));
		 
		 driver.switchTo().frame(frame1);
		 
		 driver.findElement(By.xpath("//input[@type='text']")).click();
		 
		 driver.findElement(By.xpath("//a[@ class='ui-datepicker-next ui-corner-all']")).click();
		 
		 
		 driver.findElement(By.xpath("//div[@class='ui-datepicker-title']"));
		 
		 Thread.sleep(2000);
		 
	     WebElement date = driver.findElement(By.xpath("//a[@ data-date='22']"));
	     
	     date.click();
	     
	     System.out.println("the date selected is "+date.getText());
	     
	     Thread.sleep(3000);
	     
	     driver.close();
	     
	     driver.quit();		 

	}

}
