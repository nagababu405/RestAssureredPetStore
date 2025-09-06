package api.endpoints;

//User Model

/*
 *  Pet store user model
 *  
 *  Swagger url --   base url --  https://petstore.swagger.io
 *  
 *  
 *  Create user (Post) : https://petstore.swagger.io/user/createUser
 *  
 *  Get user (Get) : https://petstore.swagger.io/user/getUserByName
 *  
 *  Update user (put) :   https://petstore.swagger.io/user/updateUser
 *  
 *  Delete user  (Delete) :  https://petstore.swagger.io/user/deleteUser
 *  
 *  
 * 
 */

public class Routes {
	
	//User model
	
	public static String base_url = "https://petstore.swagger.io/v2";
	public static String post_url = base_url+"/user";
	public static String get_url = base_url+"/user/{username}";
	public static String update_url = base_url+"/user/{username}";
	public static String delete_url = base_url+"/user/{username}";

    //Store model
	
	//Pet model

}
