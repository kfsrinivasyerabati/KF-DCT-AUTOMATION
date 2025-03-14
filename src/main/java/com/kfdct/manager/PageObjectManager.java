package com.kfdct.manager;

import java.io.IOException;

import com.kfdct.pom.LoginPage;
import com.kfdct.pom.DCTLeaderboardPage;


public class PageObjectManager {
	
	LoginPage loginPage;
	DCTLeaderboardPage leaderboardpage;
	
	public LoginPage getLoginPage() throws IOException{
		return (loginPage==null) ? loginPage = new LoginPage() : loginPage;
	}
	
	
	
	public DCTLeaderboardPage getDCTLeaderboardpage() throws IOException{
		return (leaderboardpage==null) ? leaderboardpage = new DCTLeaderboardPage(): leaderboardpage;
	

	}
	
	
}
