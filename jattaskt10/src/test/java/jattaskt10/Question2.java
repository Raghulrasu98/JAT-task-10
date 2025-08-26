package jattaskt10;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Question2 {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://jqueryui.com/droppable/");
		
		WebElement frame1 = driver.findElement(By.xpath("//iframe[@class='demo-frame']"));
		
		driver.switchTo().frame(frame1);
		
		WebElement drag = driver.findElement(By.xpath("//div[@id='draggable']"));
		
		WebElement drop = driver.findElement(By.xpath("//div[@id='droppable']"));
		
		String bg = drop.getCssValue("background-color");
		
		//System.out.println(bg);
		
		Actions dragdrop=new Actions(driver);
		
		dragdrop.dragAndDrop(drag, drop).perform();
		Thread.sleep(3000);
		
		String afterdrop=drop.getText();
		
		
		String bg1=drop.getCssValue("background-color");
		
		//System.out.println(bg1);
		
		
		if (bg!=bg1) {
			System.out.println("drag and drop operation is success and the color is changed to "+ "'"+bg1 +"'"+
					"and the text is changed to '"+afterdrop+"'");
		}
		else {
			System.out.println("drag and drop operation is unsuccess");
		}
		
	}
		
	}


