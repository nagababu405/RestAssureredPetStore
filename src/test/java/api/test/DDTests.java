package api.test;

import org.testng.Assert;
import org.testng.annotations.Test;

import api.endpoints.UserEndpoints;
import api.payload.User;
import api.utilities.DataProviders;
import io.restassured.response.Response;

public class DDTests {
	
	static User userPayload;
	
	@Test(priority =1 , dataProvider = "DummyData", dataProviderClass=DataProviders.class)
	void createMultipleUsers(String userid, String username, String fname, String laname , String email, String pwd,String ph)
	{
		int i =0;
		System.out.println(i++);
		User userPayload; 
		userPayload = new User();
		userPayload.setId(Integer.parseInt(userid));
		userPayload.setUsername(username);
		userPayload.setFirstName(fname);
		userPayload.setLastName(laname);
		userPayload.setEmail(email);
		userPayload.setPassword(pwd);
		userPayload.setPhone(ph);
		
		Response response = UserEndpoints.createUser(userPayload);
		
		Assert.assertEquals(response.getStatusCode(), 200);
	}
	
	
	@Test(priority = 2 , dataProvider = "userNames", dataProviderClass=DataProviders.class)
	void deleteMultipleUsers(String username)
	{
		
		
		int j = 0;
		System.out.println("j ="+j++);
		Response response = UserEndpoints.deleteUser(username);

		Assert.assertEquals(response.getStatusCode(), 200);
	}

}
