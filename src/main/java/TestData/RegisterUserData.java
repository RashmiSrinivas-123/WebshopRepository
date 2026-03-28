package TestData;

import org.testng.annotations.DataProvider;

import com.qa.Demoshop.utilities.FakeDataGenerator;

public class RegisterUserData {

	@DataProvider(name="regData")
	public String[][] registerData(){
		String[][] regData= new String[1][4];
		    regData[0][0]=FakeDataGenerator.getFirstname();
		    regData[0][1]=FakeDataGenerator.getLasttname();
		    regData[0][2]=FakeDataGenerator.getEmail();
		    regData[0][3]=FakeDataGenerator.getpassword();
	
	return regData;
}	

		

}
