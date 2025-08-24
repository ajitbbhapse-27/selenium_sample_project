package com.org.company;

import java.util.List;
import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class BasePage {
	
	WebDriver driver;
	
	
	BasePage(WebDriver driver){
		this.driver=driver;
	}

	
	//In this class you can write the all customize methods.
	
	/*
	 * use this method to enter value in text box
	 */
	public void sendKeys(WebElement elem,String value) {
       //handle exceptions and waiting time here
		if(elem.isDisplayed() && elem.isEnabled()) {
			elem.sendKeys(value);
		}
	}
	
	
	/*
	 * use this method to perform click operation on radio button
	 * improvements : you can add the wait time and handle the exceptions
	 */
	public void clickOnRadioButton(List<WebElement> elems,String value) {
		
		for (WebElement webElement : elems) {
			String attrValue = webElement.getAttribute("value");
			if(attrValue.equals(value)) {
				webElement.click();
				break;
			}
		}	
	}
	
	/*
	 * use this method to perform click operation on check box button
	 * improvements : you can add the wait time and handle the exceptions 
	 */
	public void clickOnCheckBox(List<WebElement> elems,Set<String> values) {
		
		for (String value : values) {
			for (WebElement webElement : elems) {
				String attrValue = webElement.getAttribute("value");
				if(attrValue.equals(value)) {
					webElement.click();
					break;
				}
			}
		}
	}
	
	/*
	 * use this method to handle click operation
	 */
	public void click(WebElement elem) {
		elem.click();
	}
}
