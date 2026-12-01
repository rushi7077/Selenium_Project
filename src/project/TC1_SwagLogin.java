package project;

import java.util.ArrayList;

import org.testng.annotations.Test;

public class TC1_SwagLogin extends Utility {
	
	SwagRepository rep = new SwagRepository();
	
	ArrayList<String>unal = read_excel("D:\\SeleniumExcel\\LoginData.xlsx","Sheet1",0);
	ArrayList<String>pwal = read_excel("D:\\SeleniumExcel\\LoginData.xlsx","Sheet1",1);
	
	
	@Test(priority = 1)
	public void login() {
		
		start_report("Swag login verification with all users");
		
		for(int i=0;i<unal.size();i++) {
			markStatus("info","Verifying login for "+unal.get(i));
			sendData(rep.emailobj,unal.get(i));
			sendData(rep.passobj,pwal.get(i));
			doClick(rep.btnobj);
			
			String actualUrl = driver.getCurrentUrl();
			if(actualUrl.contains("inventory")) {
				markStatus("pass",unal.get(i)+" is logged in successfully.");
				doClick(rep.mnubtn);
				doClick(rep.logoutbtn);
			}
			else {
				markStatus("fail",unal.get(i)+" is not logged in.");
				driver.navigate().refresh();
			}
			pause(1000);
		}
		
	}

}
