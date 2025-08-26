package jattaskt10;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Question3 {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://www.guvi.in/");
		
		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("//div[@class='⭐️rawbli-0']")).click();
		Thread.sleep(3000);
		
		driver.findElement(By.xpath("//input[@id='name']")).sendKeys("Testing");
		driver.findElement(By.xpath("//input[@id='email']")).sendKeys("testing@gmail.com");
		driver.findElement(By.xpath("//input[@id='password']")).sendKeys("Testing98");
		driver.findElement(By.xpath("//input[@id='mobileNumber']")).sendKeys("9876543210");
		driver.findElement(By.xpath("//a[@id='signup-btn']")).click();	
		System.out.println("after signup ,title of the page is "+driver.getTitle());
		Thread.sleep(3000);
		driver.findElement(By.xpath("//a[@class='login']")).click();
		driver.findElement(By.xpath("//input[@id='email']")).sendKeys("testing@gmail.com");
		driver.findElement(By.xpath("//input[@id='password']")).sendKeys("Testing123");
		driver.findElement(By.xpath("//a[@id='login-btn']")).click();
		System.out.println("afterlogin,title of the page is"+ driver.getTitle());
	    Thread.sleep(2000);
		driver.quit();

	}

}
