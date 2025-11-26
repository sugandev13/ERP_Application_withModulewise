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

public class Invoice {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver I;
		System.setProperty("webdriver.chrome.driver","D:\\New\\Lenova\\ChromeDriver\\chromedriver-win64\\chromedriver.exe");
		I = new ChromeDriver();
		
		I.get("https://erp1.cal4care.com:4002/#/login");
		I.manage().window().maximize();
		Thread.sleep(3000);
		
		WebElement logInTab = I.findElement(By.id("Login-tab"));
		logInTab.click();
		Thread.sleep(2000);
		
		WebElement sendOtp = I.findElement(By.id("send_otp_id"));
		sendOtp.click();
		Thread.sleep(1000);
		sendOtp.click();

		WebElement userName = I.findElement(By.xpath("//*[@placeholder='Username']"));
		userName.sendKeys("dev");

		WebElement passWord = I.findElement(By.xpath("//*[@placeholder='Password']"));
		passWord.sendKeys("welcome");

		sendOtp.click();
		I.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));

		WebElement oTp = I.findElement(By.xpath("//*[@formcontrolname='verify_otp_ctrl']"));
		oTp.sendKeys("654987");
		oTp.sendKeys(Keys.RETURN);
		I.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		WebElement addButton = I.findElement(By.xpath("//*[@title='Add New Quotation']"));
		
		@SuppressWarnings("deprecation")
		String toolTip = addButton.getAttribute("title");
		System.out.println("ToolTip "+ toolTip);
		
		WebElement billing = I.findElement(By.xpath("//*[@href='#/bing--']"));
		
		Actions a = new Actions(I);
		a.moveToElement(billing).build().perform();
		
		WebElement invoice = I.findElement(By.xpath("//*[@href='#/invoice']"));
		invoice.click();
		Thread.sleep(2000);
		
		WebElement addInvoice = I.findElement(By.xpath("//*[@title = 'Add New Invoice']"));
		
		@SuppressWarnings("deprecation")
		String invoiceToolTip = addInvoice.getAttribute("title");
		System.out.println(invoiceToolTip);
		
		addInvoice.click();
		Thread.sleep(2000);
		
		JavascriptExecutor js = (JavascriptExecutor)I;
		js.executeScript("window.scrollBy(0,2500)");
		
		WebElement submit = I.findElement(By.xpath("//*[@class= 'btn btn-primary mr-4']"));
		submit.click();
		
		js.executeScript("window.scrollBy(0,-2500)");
		
		WebElement billTo = I.findElement(By.xpath("(//*[@role= 'combobox'])[10]"));
		billTo.sendKeys("Suganthakumar Testing");
		Thread.sleep(5000);
		
		Select shipBy = new Select(I.findElement(By.id("Ship_By")));
		shipBy.selectByIndex(5);
		
		WebElement term = I.findElement(By.id("term"));
		term.sendKeys("Testing");
		
		WebElement ref = I.findElement(By.xpath("//*[@formcontrolname= 'ReferenceResellerName']"));
		ref.sendKeys("Automation Testing");
		
		WebElement extraLogo = I.findElement(By.xpath("(//*[@formcontrolname= 'extraLogo'])[5]"));
		extraLogo.click();
		
		WebElement productName = I.findElement(By.xpath("//*[@formcontrolname= 'pd_productName_txtbox1']"));
		productName.sendKeys("Test Product 1");
		
		WebElement quantity = I.findElement(By.xpath("//*[@formcontrolname= 'pd_quantity_txtbox1']"));
		quantity.sendKeys("4");
		
		WebElement price = I.findElement(By.xpath("//*[@formcontrolname= 'pd_sellingPrice']"));
		price.sendKeys("9");
		
		WebElement description = I.findElement(By.xpath("//*[@formcontrolname= 'pd_productName_txtArea']"));
		description.sendKeys("Test Invoice");
		
		
		submit.click();
		
		String pageTitle = I.getTitle();
		System.out.println("PageName ="+ pageTitle);
		
		String url = I.getCurrentUrl();
		System.out.println("PageURL = "+url);
		

	}

}
