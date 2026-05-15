package com.kfdct.utils.common;

import java.io.IOException;
import java.util.Properties;

import com.kfdct.utils.common.CommonVariable;

public class VariableManager {
	static Properties config = new Properties();
	//

	public void loadProperties() {

		config = new Properties();
		try {
			config.load(getClass().getResourceAsStream("/config.properties"));
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		CommonVariable.ENVIRONMENT = config.getProperty("Environment");
		CommonVariable.BROWSER = config.getProperty("browser");
		CommonVariable.USERNAME = config.getProperty("username");
		CommonVariable.PASSWORD = config.getProperty("password");
		CommonVariable.PAY_USERNAME = config.getProperty("payUsername");
		CommonVariable.PAY_PASSWORD = config.getProperty("payPassword");
		CommonVariable.TESTURL = config.getProperty("TestUrl");
		CommonVariable.STAGEURL = config.getProperty("StageUrl");
		CommonVariable.PRODEUURL = config.getProperty("ProdEUUrl");
		CommonVariable.PRODUSURL = config.getProperty("ProdUSUrl");
		CommonVariable.PRODCNURL = config.getProperty("ProdCNUrl");
		}

}
