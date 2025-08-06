package org.phone;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

public class pomClasas extends Internalstorage {
	
	
	public pomClasas() {
		// TODO Auto-generated constructor stub
		
		PageFactory.initElements(Driver, this);
	}
    
	
	private WebElement user;
	
	private WebElement passw;

	public WebElement getUser() {
		return user;
	}

	public WebElement getPassw() {
		return passw;
	}

	
}
