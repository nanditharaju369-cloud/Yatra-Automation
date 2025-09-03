package com.yatra.automation;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class YatraAutomation {

	public static void main(String[] args) throws InterruptedException {
		ChromeOptions option=new ChromeOptions();
	
		option.addArguments("--disable-notifications");
		WebDriver wd=new ChromeDriver(option);
		wd.get( "https://yatra.com");
		WebDriverWait wait=new WebDriverWait(wd, Duration.ofSeconds(20));//synchronizing the webdriver
		 wd.manage().window().maximize();
		
		 
		By DeparturebuttonLocator=By.xpath("//div[@aria-label='Departure Date inputbox' and @role='button']");
		WebElement Deparutebutton=wait.until(ExpectedConditions.elementToBeClickable(DeparturebuttonLocator));
		Deparutebutton.click();
		
		By CalenderLOcator=By.xpath("//div[@class='react-datepicker__month-container']");
		List <WebElement> Calendermonthelement=  wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(CalenderLOcator));
		System.out.println(Calendermonthelement.size());
		WebElement currentmonth=Calendermonthelement.get(1);
		
		Thread.sleep(2000);
		By DateLOcator=By.xpath(".//div[contains(@class,\"react-datepicker__day\")]");
		List <WebElement> currentmonthloc=currentmonth.findElements(DateLOcator);//telling dont foucs on enite page, just search within currentmonth webelement
		
		for(WebElement date:currentmonthloc) {
			System.out.println(date.getText());
		}
		System.out.println("----------------------------------------------------------");
		By Pricelocator=By.xpath(".//span[contains(@class,\"custom-day-content \")]");
		List <WebElement> pricelist=currentmonth.findElements(Pricelocator);
		//Creating arraylist
		List<Integer> tickerprice=new ArrayList();
		WebElement minpricelocator=null;
		for(WebElement ele:pricelist) {
			String pricetext=ele.getText().replaceAll("[^0-9]", "");
			if(!pricetext.isEmpty()) {
				tickerprice.add(Integer.parseInt(pricetext));//converting string to int
				
				
			}
			
		}
		int lowprice=Collections.min(tickerprice);
		System.out.println(lowprice);
		
		
			
		}
		
		
		
	}


