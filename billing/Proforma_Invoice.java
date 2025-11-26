package billing;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class Proforma_Invoice {

	public static void main(String[] args) throws InterruptedException {

		WebDriver PI;
		System.setProperty("webdriver.chrome.driver","D:\\New\\Lenova\\ChromeDriver\\chromedriver-win64\\chromedriver.exe");
		PI = new ChromeDriver();

		PI.get("https://erp1.cal4care.com:4002/#/login");
		PI.manage().window().maximize();
		Thread.sleep(2000);


		WebElement logInTab = PI.findElement(By.id("Login-tab"));
		logInTab.click();
		Thread.sleep(2000);

		WebElement sendOtp = PI.findElement(By.id("send_otp_id"));
		sendOtp.click();
		Thread.sleep(1000);
		sendOtp.click();

		WebElement userName = PI.findElement(By.xpath("//*[@placeholder='Username']"));
		userName.sendKeys("dev");

		WebElement passWord = PI.findElement(By.xpath("//*[@placeholder='Password']"));
		passWord.sendKeys("welcome");

		sendOtp.click();
		PI.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));

		WebElement oTp = PI.findElement(By.xpath("//*[@formcontrolname='verify_otp_ctrl']"));
		oTp.sendKeys("654987");
		oTp.sendKeys(Keys.RETURN);
		PI.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

		WebElement addButton = PI.findElement(By.xpath("//*[@title='Add New Quotation']"));

		@SuppressWarnings("deprecation")
		String toolTip = addButton.getAttribute("title");
		System.out.println("ToolTip = "+ toolTip);

		WebElement billing = PI.findElement(By.xpath("//*[@href='#/bing--']"));

		Actions a = new Actions(PI);
		a.moveToElement(billing).build().perform();

		WebElement invoice = PI.findElement(By.xpath("//*[@href='#/ProformaInvoice']"));
		invoice.click();
		Thread.sleep(2000);
		
		WebElement addPIButton = PI.findElement(By.xpath("(//*[@title='Add New Proforma Invoice'])[2]"));
		
		@SuppressWarnings("deprecation")
		String buttonName = addPIButton.getAttribute("title");
		System.out.println("Add PI Button Name = "+buttonName);
		
		addPIButton.click();
		Thread.sleep(2000);
		
		JavascriptExecutor js = (JavascriptExecutor)PI;
		js.executeScript("window.scrollBy(0,2500)");
		
		WebElement submmitButton = PI.findElement(By.xpath("(//*[contains(text(),'Submit')])[2]"));
		submmitButton.click();
		Thread.sleep(2000);
		
		js.executeScript("window.scrollBy(0,-2500)");
		
		WebElement billTo = PI.findElement(By.xpath("(//*[@role='combobox'])[10]"));
		billTo.sendKeys("Suganthakumar Testing");
		
		Select shipBy = new Select(PI.findElement(By.xpath("//*[@formcontrolname='ShipBy']")));
		shipBy.selectByVisibleText(" 50 % Advance ");
		
		WebElement term = PI.findElement(By.id("term"));
		term.sendKeys("Test Invoice");
		
		WebElement ref = PI.findElement(By.xpath("//*[@formcontrolname='ReferenceResellerName']"));
		ref.sendKeys("Test Proforma Invoice");
		
		WebElement logo = PI.findElement(By.xpath("//*[@formcontrolname='extraLogo']"));
		logo.click();
		
		WebElement exportState = PI.findElement(By.xpath("//*[@class='form-check form-check-inline radio-css']"));
		exportState.click();
		
		WebElement productName = PI.findElement(By.xpath("//*[@formcontrolname='pd_productName_txtbox1']"));
		productName.sendKeys("Test Product");
		
		WebElement quantity = PI.findElement(By.xpath("//*[@formcontrolname='pd_quantity_txtbox1']"));
		quantity.sendKeys("12");
		
		WebElement price = PI.findElement(By.xpath("//*[@formcontrolname='pd_sellingPrice']"));
		price.sendKeys("12");
		
		
		submmitButton.click();
		
		
	}

}
