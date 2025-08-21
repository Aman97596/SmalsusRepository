package smalsus;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SearchingAndSortingInTable {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver","D://chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://hhhhteams.sharepoint.com/sites/HHHH/HR/SitePages/Recruiting-Tool.aspx");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@type='email']")).sendKeys("aman.munjal@hochhuth-consulting.de");
		driver.findElement(By.xpath("//input[@id='idSIButton9']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@type='password']")).sendKeys("8D5@zy19");
		driver.findElement(By.xpath("//input[@id='idSIButton9']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@id='idSIButton9']")).click();
		String Title = driver.getTitle();
		System.out.println("Title of the page is " +  Title);
		Thread.sleep(3000);
		
		//Searching in Candidate Name Column
		WebElement Name = driver.findElement(By.xpath("//input[@id='searchCandidateName']"));
		Name.sendKeys("Shilpi Arora");
		Thread.sleep(3000);
		Name.clear();
		
		//Sorting in Candidate Name Column
		driver.findElement(By.xpath("//i[@ng-click=\"sortBy('CandidateName', false)\"]")).click();
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//i[@ng-click=\"sortBy('CandidateName', true)\"]")).click();
		
		//Searching in Email Column
		Thread.sleep(2000);
		WebElement Email = driver.findElement(By.xpath("//input[@id='searchEmail']"));
		Email.sendKeys("anastasisya93@gmail.com");
		Thread.sleep(3000);
		Email.clear();
		
		//Sorting in Email Column
		driver.findElement(By.xpath("//i[@ng-click=\"sortBy('Email', false)\"]")).click();
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//i[@ng-click=\"sortBy('Email', true)\"]")).click();
		
		//Searching in Position Column
		WebElement Position = driver.findElement(By.xpath("//input[@id='searchPositions']"));
		Position.sendKeys("Qa lead");
		Thread.sleep(3000);
		Position.clear();
		
		//Sorting in Position Column
		driver.findElement(By.xpath("//i[@ng-click=\"sortBy('Positions.Title', false)\"]")).click();
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//i[@ng-click=\"sortBy('Positions.Title', true)\"]")).click();
		
		//Searching in Status Column
		WebElement Status = driver.findElement(By.xpath("//input[@id='searchStatus0']"));
		Status.sendKeys("Rejected");
		Thread.sleep(3000);
		Status.clear();
		
		//Sorting in Status Column
		driver.findElement(By.xpath("//i[@ng-click=\"sortBy('Status0', false)\"]")).click();
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//i[@ng-click=\"sortBy('Status0', true)\"]")).click();

	}

}
