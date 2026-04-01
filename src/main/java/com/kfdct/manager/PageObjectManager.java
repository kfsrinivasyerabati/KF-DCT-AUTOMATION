package com.kfdct.manager;

import java.io.IOException;

import com.kfdct.pom.LoginPage;
import com.kfdct.pom.Onboarding;


public class PageObjectManager {
	
	LoginPage loginPage;
	Onboarding onboarding;
	
	public LoginPage getLoginPage() throws IOException{
		return (loginPage==null) ? loginPage = new LoginPage() : loginPage;
	}
	
	
	
	public Onboarding getOnboarding() throws IOException{
		return (onboarding==null) ? onboarding = new Onboarding(): onboarding;
	

	}
	
}
