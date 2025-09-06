package api.test;

import org.testng.Assert;
import org.testng.annotations.Test;

import api.endpoints.UserEndpoints;
import api.payload.User;

public class GetuserTest {
	
	
	
	@Test()
	void getUser()
	{
		
		UserEndpoints.readUser("jorge.wisoky").then().log().all();
		

	}

}
