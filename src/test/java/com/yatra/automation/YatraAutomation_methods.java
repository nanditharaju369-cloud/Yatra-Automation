package com.yatra.automation;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class YatraAutomation_methods {

	public static void main(String[] args) throws InterruptedException {
		ChromeOptions option = new ChromeOptions();

		option.addArguments("--disable-notifications");
		WebDriver wd = new ChromeDriver(option);
		wd.get("https://yatra.com");
		WebDriverWait wait = new WebDriverWait(wd, Duration.ofSeconds(20));// synchronizing the webdriver
		wd.manage().window().maximize();

	
		CLosepopup(wait);

		Clickondeparture(wait);
		// By DateLOcator =
		// By.xpath(".//div[contains(@class,\"react-datepicker__day\")]");
		// telling dont foucs on enite page,
		// just search within currentmonth
		// List<WebElement> currentmonthloc = currentmonth.findElements(DateLOcator); //
		// webelement
		WebElement currentmonthwebelement = selectmonthofcalender(wait, 0);// current month
		WebElement nextmonthwebelement = selectmonthofcalender(wait, 1);// next month

		System.out.println("----------------------------------------------------------");
		String currentmonthprice = Getmelowestprice(currentmonthwebelement);
		String Nextmonthprice = Getmelowestprice(nextmonthwebelement);
		System.out.println(currentmonthprice);
		System.out.println(Nextmonthprice);
		pricecomparison(currentmonthprice, Nextmonthprice);

	}

	public static void Clickondeparture(WebDriverWait wait) throws InterruptedException {
		By DeparturebuttonLocator = By.xpath("//div[@aria-label='Departure Date inputbox' and @role='button']");
		WebElement Deparutebutton = wait.until(ExpectedConditions.elementToBeClickable(DeparturebuttonLocator));
		Deparutebutton.click();

		Thread.sleep(2000);
	}

	// check for the signup popup screen
	public static void CLosepopup(WebDriverWait wait) {
		By popup = By.xpath("//div[contains(@class,\"style_popup\")][1]");

		try {
			WebElement popupelement = wait.until(ExpectedConditions.visibilityOfElementLocated(popup));
			// its a rule to put . while doing chaining of webelement
			WebElement crossbutton = popupelement.findElement(By.xpath(".//img[contains(@alt,\"cross\")][1]"));
			crossbutton.click();
		} catch (Exception e) {
			System.out.println("Pop out not shown on screen!!!");
		}
	}

	public static String Getmelowestprice(WebElement monthwebelement) {
		By Pricelocator = By.xpath(".//span[contains(@class,\"custom-day-content \")]");
		List<WebElement> pricelist = monthwebelement.findElements(Pricelocator);

		int minprice = Integer.MAX_VALUE;
		WebElement minpricelocator = null;
		for (WebElement ele : pricelist) {
			String pricetext = ele.getText().replaceAll("[^0-9]", "");

			if (!pricetext.isEmpty()) {
				int minprice1 = Integer.parseInt(pricetext);

				if (minprice1 < minprice) {
					minprice = minprice1;
					minpricelocator = ele;
				}
			}
		}

		// minpricelocator.click();
		WebElement rr = minpricelocator.findElement(By.xpath(".//..//.."));
		String result = rr.getAttribute("aria-label") + "  " + "Price is Rs" + minprice;
		return result;
	}

	public static WebElement selectmonthofcalender(WebDriverWait wait, int index) {
		By CalenderLOcator = By.xpath("//div[@class='react-datepicker__month-container']");

		List<WebElement> Calendermonthelement = wait
				.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(CalenderLOcator));
		System.out.println(Calendermonthelement.size());
		WebElement currentmonth = Calendermonthelement.get(index);
		return currentmonth;
	}

	public static void pricecomparison(String curr, String next) {
		int currmonthindex = curr.indexOf("Rs");
		int nextmonthindex = next.indexOf("Rs");
		System.out.println(currmonthindex);
		System.out.println(nextmonthindex);
		String Cp = curr.substring(currmonthindex + 2);
		String Np = next.substring(nextmonthindex + 2);

		int current = Integer.parseInt(Cp);
		int nextt = Integer.parseInt(Np);

		if (current < nextt) {
			System.out.println("The lowesr price between 2 months is" + " " + current);
		} else if (current == nextt) {
			System.out.println("Price is equal for both the months");
		} else {
			System.out.println("The lowesr price between 2 months is" + " " + nextt);
		}
	}
}
