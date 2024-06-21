package com.kfdct.manager;

import java.io.IOException;

import com.kfdct.pom.LoginPage;

public class PageObjectManager {
	
	LoginPage loginPage;
	
	
	public LoginPage getLoginPage() throws IOException{
		return (loginPage==null) ? loginPage = new LoginPage() : loginPage;
	}
	

	
	
}
