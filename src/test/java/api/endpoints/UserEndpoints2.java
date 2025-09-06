package api.endpoints;
import static io.restassured.RestAssured.given;

import api.payload.User;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import java.util.*; 

public class UserEndpoints2  {
	
	
	/*  UserEndpoints
	 *  Created for perform create, read, update and delete Operations (CRUD Operations)
	 *  
	 *  
	 */
	 public static String getURL(String url)
	{
		ResourceBundle resourse =  ResourceBundle.getBundle("Routes");
		return resourse.getString(url);
	}
	
	public static Response createUser(User payload)
	{
		
		
		Response response = given().contentType(ContentType.JSON)
		       .accept(ContentType.JSON)
		       .body(payload)
		       .when()
		       .post(UserEndpoints2.getURL("post_url"));
		
		return response;
		
	}
	
	public static Response readUser(String userName)
	{
		Response response = given().contentType(ContentType.JSON)
		                           .accept(ContentType.JSON)
		                           .pathParams("username", userName)
		                           .when().get(Routes.get_url);
		
		return response;
		
	}
	
	
	public static Response updateUser(String userName , User payload)
	{
		Response response = given().contentType(ContentType.JSON)
		       .accept(ContentType.JSON).pathParams("username", userName).body(payload).
	
		
		when().put(Routes.update_url);
		
		return response;
		
	}
	
	
	public static Response deleteUser(String userName )
	{
		Response response = given().contentType(ContentType.JSON)
		       .accept(ContentType.JSON).pathParams("username", userName).
	
		
		when().delete(Routes.delete_url);
		
		return response;
		
	}
	
	
	

}
