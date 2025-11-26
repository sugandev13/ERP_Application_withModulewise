package billing;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DebitNote {

	public static void main(String[] args) throws InterruptedException {

		WebDriver D;
		System.setProperty("webdriver.chrome.driver","D:\\New\\Lenova\\ChromeDriver\\chromedriver-win64\\chromedriver.exe");
		D = new ChromeDriver();

		D.get("https://erp1.cal4care.com:4002/#/login");
		D.manage().window().maximize();
		Thread.sleep(2000);

		WebElement logInTab = D.findElement(By.id("Login-tab"));
		logInTab.click();
		Thread.sleep(2000);

		WebElement userName = D.findElement(By.xpath("//*[@placeholder='Username']"));
		userName.sendKeys("dev");

		WebElement passWord = D.findElement(By.xpath("//*[@placeholder='Password']"));
		passWord.sendKeys("welcome");

		WebElement sendOtp = D.findElement(By.id("send_otp_id"));
		sendOtp.click();
		D.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));

		WebElement oTp = D.findElement(By.xpath("//*[@formcontrolname='verify_otp_ctrl']"));
		oTp.sendKeys("654987");
		oTp.sendKeys(Keys.RETURN);
		D.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

		WebElement billing = D.findElement(By.xpath("//*[@href='#/bing--']"));

		Actions action = new Actions(D);
		action.moveToElement(billing).build().perform();

		WebElement debittNote = D.findElement(By.xpath("//*[@href='#/debitnote']"));
		debittNote.click();
		Thread.sleep(2000);

		WebElement addButton = D.findElement(By.xpath("//*[@title='Add Debit Note']"));

		@SuppressWarnings("deprecation")
		String toolTipName = addButton.getAttribute("title");
		System.out.println("Add Button Name = "+toolTipName);

		addButton.click();
		Thread.sleep(2000);
		D.navigate().refresh();
		
		JavascriptExecutor j = (JavascriptExecutor)D;
		j.executeScript("window.scrollBy(0,1500)");
		Thread.sleep(2000);
		
		WebElement saveButton = D.findElement(By.xpath("(//*[contains(text(),'Save')])[20]"));
		saveButton.click();
		
		WebElement companyName = D.findElement(By.xpath("(//*[@role='combobox'])[10]"));
		companyName.sendKeys("Test");
		Thread.sleep(5000);
		
		WebElement reference = D.findElement(By.xpath("//*[@formcontrolname='reference']"));
		reference.sendKeys("Check Reference One");
		
		WebElement prodName = D.findElement(By.xpath("//*[@formcontrolname='prodName']"));
		prodName.sendKeys("Product Tow");
		
		WebElement quantity = D.findElement(By.xpath("//*[@formcontrolname='quantity']"));
		quantity.sendKeys("16");
		
		WebElement price = D.findElement(By.xpath("//*[@formcontrolname='price']"));
		price.sendKeys("11");
		
		
		saveButton.click();
		
		String pageName = D.getTitle();
		System.out.println("Page Title = "+pageName);
		
		String pageURL = D.getCurrentUrl();
		System.out.println(pageURL);
		
		//List<WebElement> firstRow = C.findElement(By.xpath("//*[@class='ng-star-inserted']"));
		
		List<WebElement> noOfRows = D.findElements(By.xpath("//*[@class='ng-star-inserted']"));
		
		int rowSize = noOfRows.size();
		System.out.println("Row Nos = "+rowSize);
		
		D.switchTo().newWindow(WindowType.TAB);
		D.get(pageURL);

	}

}
