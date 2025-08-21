package smalsus;

import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class GenericCreateTaskForSPAndGmbh {

	
		@Test
		public void Test1() throws InterruptedException {
			System.setProperty("webdriver.chrome.driver","D://chromedriver.exe");
			WebDriver driver=new ChromeDriver();
			driver.manage().window().maximize();
			driver.get("https://hhhhteams.sharepoint.com/sites/HHHH/SP/SitePages/CreateTask.aspx");
			Thread.sleep(2000);
			driver.findElement(By.xpath("//input[@type='email']")).sendKeys("aman.munjal@hochhuth-consulting.de");
			driver.findElement(By.xpath("//input[@id='idSIButton9']")).click();
			Thread.sleep(2000);
			driver.findElement(By.xpath("//input[@type='password']")).sendKeys("8D5@zy19");
			driver.findElement(By.xpath("//input[@id='idSIButton9']")).click();
			
			Thread.sleep(3000);
			driver.findElement(By.xpath("//input[@id='idSIButton9']")).click();
			
			
			Thread.sleep(3000);
			
			String Title = driver.getTitle();
			System.out.println("Title of the page is : " +  Title);
			
			WebElement EnterTaskNamee = driver.findElement(By.xpath("//input[@placeholder='Enter task Name']"));
			EnterTaskNamee.sendKeys("Test Task Automation");
			Thread.sleep(2500);
			
			WebElement taskURl = driver.findElement(By.xpath("//input[@placeholder='Enter task Url']"));
			taskURl.sendKeys("https://hhhhteams.sharepoint.com/sites/HHHH/SP/SitePages/CreateTask.aspx");
			
		
			
			Thread.sleep(2000);
			WebElement selectComponent = driver.findElement(By.xpath("//span[@title='Component Popup']"));
			selectComponent.click();
			
		
			Thread.sleep(2000);
			
			WebElement TitleSearch = driver.findElement(By.xpath("(//input[@class='m-1 on-search-cross'])[2]"));
			TitleSearch.sendKeys("Add and Connect Tool");
			
			Thread.sleep(2000);
			WebElement ComponentCheckBox = driver.findElement(By.xpath("//*[@class='form-check-input cursor-pointer']"));
			ComponentCheckBox.click();
			
			Thread.sleep(2000);
			WebElement OkButton = driver.findElement(By.xpath("//*[@class='btn btn-primary me-1']"));
			OkButton.click();
			
			Thread.sleep(2000);
			WebElement SelectProject= driver.findElement(By.xpath("(//span[@title='Component Popup'])[2]"));
			SelectProject.click();
			
			WebElement TitleSearch1 = driver.findElement(By.xpath("(//input[@class='m-1 on-search-cross'])[2]"));
			TitleSearch1.sendKeys("QA Automation");
			
			Thread.sleep(2000);
			WebElement ProjectCheckBox = driver.findElement(By.xpath("//*[@class='form-check-input cursor-pointer']"));
			ProjectCheckBox.click();
			
			Thread.sleep(2000);
			WebElement OkButton1 = driver.findElement(By.xpath("//*[@class='btn btn-primary me-1']"));
			OkButton1.click();
			
			Thread.sleep(2000);
			WebElement TypeCategory = driver.findElement(By.xpath("//*[text()=\"Bug\"]"));
			TypeCategory.click();
			
			Thread.sleep(1500);
			WebElement PriorityRank = driver.findElement(By.xpath("(//*[@class=\"subcategoryTask\"])[1]"));
			PriorityRank.click();
			
			Thread.sleep(1500);
			WebElement Time = driver.findElement(By.xpath("//*[text()='Very Quick']"));
			Time.click();
			
			Thread.sleep(1500);
			WebElement DueDate = driver.findElement(By.xpath("//*[@id='ThisMonth']"));
			DueDate.click();
			
			Thread.sleep(1500);
			WebElement SubmitButton = driver.findElement(By.xpath("//*[text()='Submit']"));
			SubmitButton.click();
			
			Thread.sleep(3000);
			driver.findElement(By.xpath("//input[@type='date']")).sendKeys("07/05/2024");
			
			Thread.sleep(2000);
			driver.findElement(By.xpath("(//input[@type='date'])[2]")).sendKeys("01/10/2024");
			
			Select objSelect = new Select(driver.findElement(By.className("form-select")));
			
			objSelect.selectByIndex(2);
			
			Thread.sleep(3000);
			JavascriptExecutor js = (JavascriptExecutor) driver;
			// WebElement Element = driver.findElement(By.xpath("(//span[@class='svg__iconbox svg__icon--editBox'])[5]"));
			//js.executeScript("arguments[0].scrollIntoView();",Element );
			//Element.click();
			Thread.sleep(3000);
			//driver.findElement(By.xpath("//input[@title='Title']")).sendKeys("SharePoint Framework - SPFx Issues and Bug fixing");
			//Thread.sleep(3000);
			//driver.findElement(By.xpath("(//input[@type='checkbox'])[16]")).click();
			//Thread.sleep(3000);
			//driver.findElement(By.xpath("//button[text()='OK']")).click();
			
		//	driver.findElement(By.xpath("")).click();
		//	Runtime.getRuntime().exec("./autoIT/TestImage.exe.jpg");
			
			Thread.sleep(2000);
			driver.findElement(By.xpath("//div[@class='public-DraftStyleDefault-block public-DraftStyleDefault-ltr']")).sendKeys("This is a Test task point 1");
			Thread.sleep(4000);
			WebElement Element = driver.findElement(By.xpath("//button[text()='Add Sub-Text Box']"));
			js.executeScript("arguments[0].scrollIntoView();",Element );
			Thread.sleep(2000);
			Element.click();
			
			Thread.sleep(2000);
			driver.findElement(By.xpath("//textarea[@class='form-control SubTestLeftBorder']")).sendKeys("This is test point 1.1");
			Thread.sleep(2000);
			driver.findElement(By.xpath("//button[text()='Add Sub-Text Box']")).click();
			Thread.sleep(2000);
			driver.findElement(By.xpath("(//textarea[@class='form-control SubTestLeftBorder'])[2]")).sendKeys("This is test point 1.2");
			Thread.sleep(2000);
			 WebElement Element2 = driver.findElement(By.xpath("//button[text()='Add New Box']"));
			js.executeScript("arguments[0].scrollIntoView();",Element2 );
			Element2.click();
			Thread.sleep(2000);
			driver.findElement(By.xpath("(//textarea[@class='form-control'])[2]")).sendKeys("This is a Test task point 2");
			Thread.sleep(2000);
			WebElement Element3 = driver.findElement(By.xpath("//button[text()='Add New Box']"));
			js.executeScript("arguments[0].scrollIntoView();",Element3 );
			Element3.click();
			
		
			
			Thread.sleep(2000);
			driver.findElement(By.xpath("(//textarea[@class='form-control'])[3]")).sendKeys("This is a Test task point 3");
			
			
			driver.findElement(By.xpath("//button[@class='btn btn-primary mx-1 px-3']")).click();
			Thread.sleep(3000);
			driver.navigate().refresh();
			Thread.sleep(5000);
			driver.findElement(By.xpath("//a[@title='Edit']")).click(); 
			
			Thread.sleep(3000);
			
			driver.findElement(By.xpath("(//textarea[@placeholder='Enter your comments here'])[2]")).sendKeys("This is a test Comment");
			Thread.sleep(2000);
			driver.findElement(By.xpath("(//button[text()='Post'])[2]")).click();
			Thread.sleep(2000);
			driver.findElement(By.xpath("(//span[@class='svg__iconbox svg__icon--editBox'])[11]")).click();
			Thread.sleep(2000);
			driver.findElement(By.xpath("(//input[@class='radio'])[12]")).click();
			
			Thread.sleep(3000);
			WebElement PointUpdated = driver.findElement(By.xpath("//div[@class='public-DraftStyleDefault-block public-DraftStyleDefault-ltr']"));
			js.executeScript("arguments[0].scrollIntoView();",PointUpdated );
			Thread.sleep(2000);
			
			//PointUpdated.clear();
			Thread.sleep(2000);
			PointUpdated.sendKeys("This is updated version of point 1");
			Thread.sleep(2000);
			
			WebElement firstSubpoint = driver.findElement(By.xpath("//textarea[@class='form-control SubTestLeftBorder']"));
		//	firstSubpoint.clear();
			
			firstSubpoint.sendKeys("This is updated version of Point 1.1");
			
			driver.findElement(By.xpath("//button[@class='btn btn-primary mx-1 px-3']")).click();
			Thread.sleep(6000);
			
			driver.get("https://hhhhteams.sharepoint.com/sites/HHHH/SP/SitePages/Team-Portfolio.aspx");
			Thread.sleep(10000);
			
			driver.findElement(By.xpath("//input[@title='Title']")).sendKeys("Test Task Automation");
			Thread.sleep(5000);
			
			driver.findElement(By.xpath("//span[text()='Test Task Automation']")).click();
			
			

		}

		// Test Case 2
		@Test
		public void test2() throws InterruptedException {
			System.setProperty("webdriver.chrome.driver","D://chromedriver.exe");
			WebDriver driver=new ChromeDriver();
			driver.manage().window().maximize();
			driver.get("https://hhhhteams.sharepoint.com/sites/HHHH/GmBH/SitePages/CreateTask.aspx");
			Thread.sleep(2000);
			driver.findElement(By.xpath("//input[@type='email']")).sendKeys("aman.munjal@hochhuth-consulting.de");
			driver.findElement(By.xpath("//input[@id='idSIButton9']")).click();
			Thread.sleep(2000);
			driver.findElement(By.xpath("//input[@type='password']")).sendKeys("8D5@zy19");
			driver.findElement(By.xpath("//input[@id='idSIButton9']")).click();
			
			Thread.sleep(3000);
			driver.findElement(By.xpath("//input[@id='idSIButton9']")).click();
			
			
			Thread.sleep(3000);
			
			String Title = driver.getTitle();
			System.out.println("Title of the page is : " +  Title);
			
			WebElement EnterTaskNamee = driver.findElement(By.xpath("//input[@placeholder='Enter task Name']"));
			EnterTaskNamee.sendKeys("Test Task Automation");
			Thread.sleep(2500);
			
			WebElement taskURl = driver.findElement(By.xpath("//input[@placeholder='Enter task Url']"));
			taskURl.sendKeys("https://hhhhteams.sharepoint.com/sites/HHHH/GmBH/SitePages/CreateTask.aspx");
			
		
			
			Thread.sleep(2000);
			//WebElement selectComponent = driver.findElement(By.xpath("//span[@title='Component Popup']"));
			//selectComponent.click();
			
		
			//Thread.sleep(4000);
			
			//WebElement TitleSearch = driver.findElement(By.xpath("//input[@title='Title']"));
		//	TitleSearch.sendKeys("Test component");
			
			//Thread.sleep(2000);
			//WebElement ComponentCheckBox = driver.findElement(By.xpath("//*[@class='form-check-input cursor-pointer']"));
			//ComponentCheckBox.click();
			
		//	Thread.sleep(2000);
		//	WebElement OkButton = driver.findElement(By.xpath("//*[@class='btn btn-primary me-1']"));
		//	OkButton.click();
			
		//	Thread.sleep(2000);
		//	WebElement SelectProject= driver.findElement(By.xpath("(//span[@title='Component Popup'])[2]"));
		//	SelectProject.click();
			
		//	Thread.sleep(2000);
		//	WebElement TitleSearch2 = driver.findElement(By.xpath("//input[@placeholder='Title']"));
		//	TitleSearch2.sendKeys("test project");
		//	Thread.sleep(2000); 
			
		//	WebElement ProjectCheckBox = driver.findElement(By.xpath("//*[@class='form-check-input cursor-pointer']"));
		//	ProjectCheckBox.click();
			
		//	Thread.sleep(2000);
		//	WebElement OkButton1 = driver.findElement(By.xpath("//*[@class='btn btn-primary me-1']"));
		//	OkButton1.click();
			
			Thread.sleep(2000);
			WebElement TypeCategory = driver.findElement(By.xpath("//*[text()=\"Bug\"]"));
			TypeCategory.click();
			
			Thread.sleep(1500);
			WebElement PriorityRank = driver.findElement(By.xpath("(//*[@class=\"subcategoryTask\"])[1]"));
			PriorityRank.click();
			
			Thread.sleep(1500);
			WebElement Time = driver.findElement(By.xpath("//*[text()='Very Quick']"));
			Time.click();
			
			Thread.sleep(1500);
			WebElement DueDate = driver.findElement(By.xpath("//*[@id='ThisMonth']"));
			DueDate.click();
			
			Thread.sleep(1500);
			WebElement SubmitButton = driver.findElement(By.xpath("//*[text()='Submit']"));
			SubmitButton.click();
			
			Thread.sleep(3000);
			driver.findElement(By.xpath("//input[@type='date']")).sendKeys("07/05/2024");
			
			Thread.sleep(2000);
			driver.findElement(By.xpath("(//input[@type='date'])[2]")).sendKeys("01/10/2024");
			
			Select objSelect = new Select(driver.findElement(By.className("form-select")));
			
			objSelect.selectByIndex(2);
			
			Thread.sleep(3000);
			JavascriptExecutor js = (JavascriptExecutor) driver;
			// WebElement Element = driver.findElement(By.xpath("(//span[@class='svg__iconbox svg__icon--editBox'])[5]"));
			//js.executeScript("arguments[0].scrollIntoView();",Element );
			//Element.click();
			Thread.sleep(3000);
			//driver.findElement(By.xpath("//input[@title='Title']")).sendKeys("SharePoint Framework - SPFx Issues and Bug fixing");
			//Thread.sleep(3000);
			//driver.findElement(By.xpath("(//input[@type='checkbox'])[16]")).click();
			//Thread.sleep(3000);
			//driver.findElement(By.xpath("//button[text()='OK']")).click();
			
		//	driver.findElement(By.xpath("")).click();
		//	Runtime.getRuntime().exec("./autoIT/TestImage.exe.jpg");
			
			Thread.sleep(2000);
			driver.findElement(By.xpath("//div[@class='public-DraftStyleDefault-block public-DraftStyleDefault-ltr']")).sendKeys("This is a Test task point 1");
			Thread.sleep(4000);
			WebElement Element = driver.findElement(By.xpath("//button[text()='Add Sub-Text Box']"));
			js.executeScript("arguments[0].scrollIntoView();",Element );
			Thread.sleep(2000);
			Element.click();
			
			Thread.sleep(2000);
			driver.findElement(By.xpath("//textarea[@class='form-control SubTestLeftBorder']")).sendKeys("This is test point 1.1");
			Thread.sleep(2000);
			driver.findElement(By.xpath("//button[text()='Add Sub-Text Box']")).click();
			Thread.sleep(2000);
			driver.findElement(By.xpath("(//textarea[@class='form-control SubTestLeftBorder'])[2]")).sendKeys("This is test point 1.2");
			Thread.sleep(2000);
			 WebElement Element2 = driver.findElement(By.xpath("//button[text()='Add New Box']"));
			js.executeScript("arguments[0].scrollIntoView();",Element2 );
			Element2.click();
			Thread.sleep(2000);
			driver.findElement(By.xpath("(//textarea[@class='form-control'])[2]")).sendKeys("This is a Test task point 2");
			Thread.sleep(2000);
			WebElement Element3 = driver.findElement(By.xpath("//button[text()='Add New Box']"));
			js.executeScript("arguments[0].scrollIntoView();",Element3 );
			Element3.click();
			
		
			
			Thread.sleep(2000);
			driver.findElement(By.xpath("(//textarea[@class='form-control'])[3]")).sendKeys("This is a Test task point 3");
			
			
			driver.findElement(By.xpath("//button[@class='btn btn-primary mx-1 px-3']")).click();
			Thread.sleep(3000);
			driver.navigate().refresh();
			Thread.sleep(5000);
			driver.findElement(By.xpath("//a[@title='Edit']")).click(); 
			
			Thread.sleep(3000);
			
			driver.findElement(By.xpath("(//textarea[@placeholder='Enter your comments here'])[2]")).sendKeys("This is a test Comment");
			Thread.sleep(2000);
			driver.findElement(By.xpath("(//button[text()='Post'])[2]")).click();
			Thread.sleep(2000);
			driver.findElement(By.xpath("(//span[@class='svg__iconbox svg__icon--editBox'])[11]")).click();
			Thread.sleep(2000);
			driver.findElement(By.xpath("(//input[@class='radio'])[12]")).click();
			
			Thread.sleep(3000);
			WebElement PointUpdated = driver.findElement(By.xpath("//div[@class='public-DraftStyleDefault-block public-DraftStyleDefault-ltr']"));
			js.executeScript("arguments[0].scrollIntoView();",PointUpdated );
			Thread.sleep(2000);
			
			//PointUpdated.clear();
			Thread.sleep(2000);
			PointUpdated.sendKeys("This is updated version of point 1");
			Thread.sleep(2000);
			
			WebElement firstSubpoint = driver.findElement(By.xpath("//textarea[@class='form-control SubTestLeftBorder']"));
		//	firstSubpoint.clear();
			
			firstSubpoint.sendKeys("This is updated version of Point 1.1");
			
			driver.findElement(By.xpath("//button[@class='btn btn-primary mx-1 px-3']")).click();
			Thread.sleep(6000);
			
			driver.get("https://hhhhteams.sharepoint.com/sites/HHHH/GmBH/SitePages/Team-Portfolio.aspx");
			Thread.sleep(10000);
			
			driver.findElement(By.xpath("//input[@title='Title']")).sendKeys("Test Task Automation");
			Thread.sleep(5000);
			
			driver.findElement(By.xpath("//span[text()='Test Task Automation']")).click();
			

		}

	
	

}
