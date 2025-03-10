package com.kfdct.manager;

import java.io.IOException;

import com.kfdct.pom.DCTLeaderboardPage;
import com.kfdct.pom.LoginPage;

public class PageObjectManager<DCTLeaderboardpage> {
	
	
	DCTLeaderboardPage leaderboardpage;
	
	public DCTLeaderboardPage getDCTLeaderboardpage() throws IOException{
		return (leaderboardpage==null) ? leaderboardpage = new DCTLeaderboardPage(): leaderboardpage;
	}
}
