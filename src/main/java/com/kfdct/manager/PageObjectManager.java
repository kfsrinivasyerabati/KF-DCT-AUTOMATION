package com.kfdct.manager;

import java.io.IOException;

import com.kfdct.pom.LoginPage;
import com.kfdct.pom.Onboarding;
import com.kfdct.pom.PayUserLogin;


public class PageObjectManager {
	
	LoginPage loginPage;
	PayUserLogin payUserLogin;
	Onboarding onboarding;
	
	public LoginPage getLoginPage() throws IOException{
		return (loginPage==null) ? loginPage = new LoginPage() : loginPage;
	}

	public PayUserLogin getPayUserLogin() throws IOException {
		return (payUserLogin == null) ? payUserLogin = new PayUserLogin() : payUserLogin;
	}

	public Onboarding getOnboarding() throws IOException{
		return (onboarding==null) ? onboarding = new Onboarding(): onboarding;
	

	}
	
}
