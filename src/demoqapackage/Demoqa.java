package demoqapackage;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchSessionException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


public class Demoqa {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\raji\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.get("https://demoqa.com/");
		driver.manage().window().maximize();
		Thread.sleep(3000);
		
		WebElement elements=driver.findElement(By.xpath("//*[@id=\"app\"]/div/div/div[2]/div/div[1]/div/div[3]/h5"));
		
		elements.click();
		WebElement textbox=driver.findElement(By.id("item-0"));
		textbox.click();
		Thread.sleep(3000);
		
		WebElement fullname=driver.findElement(By.id("userName"));
		fullname.sendKeys("Raji");
		WebElement email=driver.findElement(By.id("userEmail"));
		email.sendKeys("Raji@gmail.com");
		WebElement address=driver.findElement(By.id("currentAddress"));
		address.sendKeys("Gracevilla");
		WebElement address1=driver.findElement(By.id("permanentAddress"));
		address1.sendKeys("Gracevilla");
		
		
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(1000));
		WebElement submit=wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("submit")));
		submit.click();
		Thread.sleep(3000);
		
		WebElement checkbox=driver.findElement(By.xpath("//*[@id=\"item-1\"]/span"));
		checkbox.click();
		Thread.sleep(3000);
		WebElement check=driver.findElement(By.xpath("//*[@id=\"tree-node\"]/ol/li/span/label/span[3]"));
		check.click();
		Thread.sleep(3000);
		WebElement radiobutton=driver.findElement(By.xpath("//*[@id=\"item-2\"]/span"));
		radiobutton.click();
		Thread.sleep(3000);
		WebElement button=driver.findElement(By.xpath("//*[@id=\"app\"]/div/div/div/div[2]/div[2]/div[2]/label"));
		button.click();
		Thread.sleep(3000);
		WebElement webtables=driver.findElement(By.xpath("//*[@id=\"item-3\"]/span"));
		webtables.click();
		Thread.sleep(3000);
		WebElement add=driver.findElement(By.id("addNewRecordButton"));
		add.click();
		Thread.sleep(3000);
		WebElement firstname=driver.findElement(By.id("firstName"));
		firstname.sendKeys("Raji");
		WebElement lastname=driver.findElement(By.id("lastName"));
		lastname.sendKeys("koshy");
		WebElement email1=driver.findElement(By.id("userEmail"));
		email1.sendKeys("raji@gmail.com");
		WebElement age =driver.findElement(By.id("age"));
		age.sendKeys("35");
		WebElement salary =driver.findElement(By.id("salary"));
		salary.sendKeys("30000");
		WebElement department=driver.findElement(By.id("department"));
		department.sendKeys("IT");
		WebElement submit1=driver.findElement(By.id("submit"));
		submit1.click();
		Thread.sleep(3000);
		WebElement buttons=driver.findElement(By.xpath("//*[@id=\"item-4\"]/span"));
		buttons.click();
		Thread.sleep(3000);
		WebElement doubleclick=driver.findElement(By.id("doubleClickBtn"));
		Actions click=new Actions(driver);
		click.doubleClick(doubleclick).perform();
		Thread.sleep(3000);
		
		WebElement rightclick=driver.findElement(By.id("rightClickBtn"));
		Actions right=new Actions(driver);
		right.contextClick(rightclick).perform();
		Thread.sleep(3000);
		WebElement clickme=driver.findElement(By.xpath("/html/body/div[2]/div/div/div/div[2]/div[2]/div[3]/button"));
		clickme.click();
		Thread.sleep(3000);
		WebElement links=driver.findElement(By.id("item-5"));
		links.click();
		Thread.sleep(3000);
		WebElement home=driver.findElement(By.linkText("Home"));
		home.click();
		Thread.sleep(3000);
		String  parentwindow=driver.getWindowHandle();
		Set<String> allwindows=driver.getWindowHandles();
		for(String window:allwindows) {
			if(!window.equals(parentwindow)) {
				driver.switchTo().window(window);
			driver.close();
		}
	}
			driver.switchTo().window(parentwindow);
			Thread.sleep(2000);
			
				
		WebElement created=driver.findElement(By.id("created"));
		created.click();
		Thread.sleep(2000);
		
		WebElement nocontent =driver.findElement(By.id("no-content"));
		nocontent.click();
		Thread.sleep(2000);
		
		WebElement moved =driver.findElement(By.id("moved"));
		moved.click();
		Thread.sleep(2000);
		WebElement badrequest =driver.findElement(By.id("bad-request"));
		badrequest.click();
		Thread.sleep(2000);
		WebElement unauthorised =driver.findElement(By.id("unauthorized"));
		unauthorised.click();
		Thread.sleep(2000);
		WebElement forbidden =driver.findElement(By.id("forbidden"));
		forbidden.click();
		Thread.sleep(2000);
		WebElement notfound=driver.findElement(By.id("invalid-url"));
		notfound.click();
		Thread.sleep(2000);
		WebElement brokenlinkimages=driver.findElement(By.xpath("//*[@id=\"item-6\"]/span"));
		brokenlinkimages.click();
		
		WebElement validlink=driver.findElement(By.linkText("Click here for valid link"));
		validlink.click();
		Thread.sleep(2000);
		
		 driver.navigate().back();
		WebElement brokenlinks=driver.findElement(By.xpath("//*[@id=\"item-6\"]/span"));
		brokenlinks.click();
		Thread.sleep(2000);
		 driver.navigate().back();

	    WebElement uploadDownloadMenu = driver.findElement(By.xpath("//*[@id=\"item-7\"]/svg/path"));
	    uploadDownloadMenu.click();
		
		Thread.sleep(2000);
		WebElement download=driver.findElement(By.id("downloadButton"));
		download.click();
		Thread.sleep(2000);
		WebElement upload=driver.findElement(By.id("uploadFile"));
		upload.sendKeys("C:\\Users\\hp\\Documents\\alby.txt");
	    Thread.sleep(2000);		
	    WebElement dynamic=driver.findElement(By.xpath("//*[@id=\"item-8\"]/span"));
		dynamic.click();
		Thread.sleep(2000);
		WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(10));
	    WebElement buttonenable = wait.until(ExpectedConditions.elementToBeClickable(By.id("enableAfter")));
		
		buttonenable.click();
		Thread.sleep(2000);
		driver.quit();



	}

}
