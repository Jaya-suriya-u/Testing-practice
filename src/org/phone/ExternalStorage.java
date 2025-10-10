package org.phone;

public class ExternalStorage extends Internalstorage {
	
	public static void main(String[] args) {
		
		browser("https://www.instagram.com/");
		
		findID("//input[@name='email']");
		
		
		
		
		sendkey(findID("//input[@name='email']"),"surya");
		
		//findName("pass");
		
		findID("//input[@name='pass']");
		
		//urlid("pass");
		
		sendkey(findID("//input[@data-testid='royal-pass']"),"prrethi");
		
		sumbit("//button[@type='submit']");
		
		sumbit("//a[@data-testid='open-registration-form-button']");
		
		waitt(3000);
		
		

		
		browser("https://www.youtube.com/");
		
		
		morsee(findID("//input[@name=\"search_query\"]"),"GBU trailer");
		
		
		
		//mossee(findID("//yt-formatted-string[@aria-label='Good Bad Ugly Tamil Trailer | Ajith Kumar | Trisha | Adhik Ravichandran | Mythri Movie Makers by Mythri Movie Makers 14,908,646 views 18 hours ago 2 minutes, 2 seconds']"));
		
		
		
		
		
		
	}
	
	
	

}
