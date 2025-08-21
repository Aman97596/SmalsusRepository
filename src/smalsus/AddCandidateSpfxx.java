package smalsus;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AddCandidateSpfxx {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver","D://chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://hhhhteams.sharepoint.com/sites/HHHH/HR/SitePages/RecruitmentTool.aspx");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@type='email']")).sendKeys("aman.munjal@hochhuth-consulting.de");
		driver.findElement(By.xpath("//input[@id='idSIButton9']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@type='password']")).sendKeys("8D5@zy19");
		driver.findElement(By.xpath("//input[@id='idSIButton9']")).click();
		
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@type='submit']")).click();
	//	driver.findElement(By.xpath("//*[text()='Use a different account']")).click();
	//	Thread.sleep(2000);
	//	driver.findElement(By.xpath("//*[text()='aman.munjal@hochhuth-consulting.de']")).click();
	//	Thread.sleep(2000);
		Thread.sleep(3000);
		String Title = driver.getTitle();
		System.out.println("Title of the page is " +  Title);
		WebElement AddCandidate = driver.findElement(By.xpath("//*[@class= \"btnCol btn btn-primary\"]"));
		AddCandidate.click();
		Thread.sleep(2000);
		WebElement Profile = driver.findElement(By.xpath("//*[@class = 'form-control']"));
		Profile.sendKeys("Test Candidate");
		
		
		
		Thread.sleep(2000);
		WebElement TotalYearsofProfessionalExp = driver.findElement(By.xpath("(//*[@class='form-control'])[2]"));
		TotalYearsofProfessionalExp.sendKeys("2");
		Thread.sleep(2000);
		
		Thread.sleep(2000);
		WebElement months = driver.findElement(By.xpath("//*[@placeholder= 'Months']"));
		months.sendKeys("2");
		
		Thread.sleep(2000);
		WebElement phonenumber = driver.findElement(By.xpath("(//*[@class='form-control'])[4]"));
		phonenumber.sendKeys("3282828282");
		
		Thread.sleep(2500);
		WebElement SelectPosition = driver.findElement(By.xpath("(//span[@class='ms-Dropdown-caretDownWrapper caretDownWrapper-197'])"));
		SelectPosition.click();
		
		Thread.sleep(3000);
		
		WebElement selectposition1 = driver.findElement(By.xpath("(//*[@class= 'ms-Dropdown-optionText dropdownOptionText-214'])[5]"));
		selectposition1.click();
		
		Thread.sleep(2000);
		WebElement ApplicationDate = driver.findElement(By.xpath("(//*[@class='form-control'])[5]"));
		ApplicationDate.sendKeys("12/27/2023");
		
		Thread.sleep(2000);
		WebElement Email = driver.findElement(By.xpath("//*[@type='email']"));
		Email.sendKeys("test@gmail.com");
		
		Thread.sleep(2000);
		WebElement rec = driver.findElement(By.xpath("(//*[@class='ms-Dropdown-caretDownWrapper caretDownWrapper-197'])[2]"));
		rec.click();
		
		Thread.sleep(2000);
		WebElement RccAction = driver.findElement(By.xpath("(//*[@class ='ms-Button-flexContainer flexContainer-214'])[2]"));
		RccAction.click();
		
		Thread.sleep(2000);
		WebElement platform = driver.findElement(By.xpath("//*[@class= 'me-1 form-check-input cursor-pointer']"));
		platform.click();
		
		Thread.sleep(2000);
        WebElement cover = driver.findElement(By.xpath("//*[@class='public-DraftStyleDefault-block public-DraftStyleDefault-ltr']"));
        cover.sendKeys("test cover");
        
        Thread.sleep(2000);
       
        WebElement SaveButton = driver.findElement(By.xpath("//*[text()='Save']"));
        SaveButton.click();
        Thread.sleep(2000);
		
        
        JavascriptExecutor js = (JavascriptExecutor) driver;
		 WebElement Element = driver.findElement(By.xpath("//a[@title='Test Candidate']"));
		js.executeScript("arguments[0].scrollIntoView();",Element );
        
		Thread.sleep(3000);
        Element.click();
        

	}

}
