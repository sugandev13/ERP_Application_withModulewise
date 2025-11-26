package billing;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class CreditNote {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver C;
		System.setProperty("webdriver.chrome.driver","D:\\New\\Lenova\\ChromeDriver\\chromedriver-win64\\chromedriver.exe");
		C = new ChromeDriver();
		
		C.get("https://erp1.cal4care.com:4002/#/login");
		C.manage().window().maximize();
		Thread.sleep(2000);
		
		WebElement logInTab = C.findElement(By.id("Login-tab"));
		logInTab.click();
		Thread.sleep(2000);
		
		WebElement userName = C.findElement(By.xpath("//*[@placeholder='Username']"));
		userName.sendKeys("dev");
		
		WebElement passWord = C.findElement(By.xpath("//*[@placeholder='Password']"));
		passWord.sendKeys("welcome");
		
		WebElement sendOtp = C.findElement(By.id("send_otp_id"));
		sendOtp.click();
		C.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
		
		WebElement oTp = C.findElement(By.xpath("//*[@formcontrolname='verify_otp_ctrl']"));
		oTp.sendKeys("654987");
		oTp.sendKeys(Keys.RETURN);
		C.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		WebElement billing = C.findElement(By.xpath("//*[@href='#/bing--']"));
		
		Actions action = new Actions(C);
		action.moveToElement(billing).build().perform();
		
		WebElement creditNote = C.findElement(By.xpath("//*[@href='#/creditnote']"));
		creditNote.click();
		Thread.sleep(2000);
		
		WebElement addButton = C.findElement(By.xpath("//*[@title='Add Credit Note']"));
		
		@SuppressWarnings("deprecation")
		String toolTipName = addButton.getAttribute("title");
		System.out.println("Add Button Name = "+toolTipName);
		
		addButton.click();
		Thread.sleep(2000);
		C.navigate().refresh();
		
		JavascriptExecutor js = (JavascriptExecutor)C;
		js.executeScript("window.scrollBy(0,1500)");
		Thread.sleep(2000);
		js.executeScript("window.scrollBy(0,-1500)");
		
		WebElement saveButton = C.findElement(By.xpath("(//*[contains(text(),'Save')])[20]"));
		saveButton.click();
		
		WebElement companyName = C.findElement(By.xpath("(//*[@role='combobox'])[10]"));
		companyName.sendKeys("Test");
		Thread.sleep(5000);
		
		WebElement reference = C.findElement(By.xpath("//*[@formcontrolname='reference']"));
		reference.sendKeys("Check Reference One");
		
		WebElement prodName = C.findElement(By.xpath("//*[@formcontrolname='prodName']"));
		prodName.sendKeys("Product Tow");
		
		WebElement quantity = C.findElement(By.xpath("//*[@formcontrolname='quantity']"));
		quantity.sendKeys("16");
		
		WebElement price = C.findElement(By.xpath("//*[@formcontrolname='price']"));
		price.sendKeys("11");
		
		
		saveButton.click();
		
		String pageName = C.getTitle();
		System.out.println("Page Title = "+pageName);
		
		String pageURL = C.getCurrentUrl();
		System.out.println(pageURL);
		
		//List<WebElement> firstRow = C.findElement(By.xpath("//*[@class='ng-star-inserted']"));
		
		List<WebElement> noOfRows = C.findElements(By.xpath("//*[@class='ng-star-inserted']"));
		
		int rowSize = noOfRows.size();
		System.out.println("Row Nos = "+rowSize);
		

	}

}
