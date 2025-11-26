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

public class PrepaidNote {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver P;
		System.setProperty("webdriver.chrome.driver","D:\\New\\Lenova\\ChromeDriver\\chromedriver-win64\\chromedriver.exe");
		P = new ChromeDriver();

		P.get("https://erp1.cal4care.com:4002/#/login");
		P.manage().window().maximize();
		Thread.sleep(2000);

		WebElement logInTab = P.findElement(By.id("Login-tab"));
		logInTab.click();
		Thread.sleep(2000);

		WebElement userName = P.findElement(By.xpath("//*[@placeholder='Username']"));
		userName.sendKeys("dev");

		WebElement passWord = P.findElement(By.xpath("//*[@placeholder='Password']"));
		passWord.sendKeys("welcome");

		WebElement sendOtp = P.findElement(By.id("send_otp_id"));
		sendOtp.click();
		P.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));

		WebElement oTp = P.findElement(By.xpath("//*[@formcontrolname='verify_otp_ctrl']"));
		oTp.sendKeys("654987");
		oTp.sendKeys(Keys.RETURN);
		P.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

		WebElement billing = P.findElement(By.xpath("//*[@href='#/bing--']"));

		Actions action = new Actions(P);
		action.moveToElement(billing).build().perform();

		WebElement debittNote = P.findElement(By.xpath("//*[@href='#/prepaidnote']"));
		debittNote.click();
		Thread.sleep(2000);

		WebElement addButton = P.findElement(By.xpath("//*[@title='Add Prepaid Note']"));

		@SuppressWarnings("deprecation")
		String toolTipName = addButton.getAttribute("title");
		System.out.println("Add Button Name = "+toolTipName);

		addButton.click();
		Thread.sleep(2000);
		P.navigate().refresh();
		
		JavascriptExecutor j = (JavascriptExecutor)P;
		j.executeScript("window.scrollBy(0,1500)");
		Thread.sleep(2000);
		j.executeScript("window.scrollBy(0,-1500)");
		
		WebElement saveButton = P.findElement(By.xpath("(//*[contains(text(),'Save')])[20]"));
		saveButton.click();
		
		WebElement companyName = P.findElement(By.xpath("(//*[@role='combobox'])[10]"));
		companyName.sendKeys("Test");
		Thread.sleep(5000);
		
		WebElement reference = P.findElement(By.xpath("//*[@formcontrolname='reference']"));
		reference.sendKeys("Check Reference One");
		
		WebElement prodName = P.findElement(By.xpath("//*[@formcontrolname='prodName']"));
		prodName.sendKeys("Product Tow");
		
		WebElement quantity = P.findElement(By.xpath("//*[@formcontrolname='quantity']"));
		quantity.sendKeys("16");
		
		WebElement price = P.findElement(By.xpath("//*[@formcontrolname='price']"));
		price.sendKeys("11");
		
		
		saveButton.click();
		
		String pageName = P.getTitle();
		System.out.println("Page Title = "+pageName);
		
		String pageURL = P.getCurrentUrl();
		System.out.println(pageURL);
		
		//List<WebElement> firstRow = C.findElement(By.xpath("//*[@class='ng-star-inserted']"));
		
		List<WebElement> noOfRows = P.findElements(By.xpath("//*[@class='ng-star-inserted']"));
		
		int rowSize = noOfRows.size();
		System.out.println("Row Nos = "+rowSize);
		
		P.switchTo().newWindow(WindowType.TAB);
		P.get(pageURL);

	}

}
