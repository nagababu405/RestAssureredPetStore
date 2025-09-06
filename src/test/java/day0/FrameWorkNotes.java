package day0;

public class FrameWorkNotes {
	
	/*
	 * 
	 * Framework -- Maintaing of all projected related files
	 * 
	 * 
	 * Objectives
	 * ........
	 * 1) Re usablity
	 * 2) Maintainablity
	 * 3) Readablity
	 * 
	 * 
	 * We are following  
	 * Hybrid driven frame work
	 * 
	 * Phases
	 * 
	 * 1) Understanding requirment
	 *     -Functional specifications(Static)
	 *     -Swagger 
	 * 2) Choose automation tool  (Depends on many factors budget , skilset of team, technology they have used)
	 * 
	 * 3) Design
	 * 
	 * 4) Devlopment
	 * 
	 * 5) Ececution + CI
	 *    
	 * 
	 *
	 */
	
	/*
	 * Frame work steps
	 *
	 *Pre -requsite
	 * ----------------------
	 * Step 1 : Create Maven project
	 *  
	 * Step 2 : Add all required  dependencies in pom.xml (Testng, log4j, Apachepoi, json.faker )
	 * 
	 * Step 3 : Create folder Strcuture  (api.endpoints / api.test/ api.utilities)
	 * 
	 * ------------------------
	 * 
	 * Step 4 : Create Routes.java --- contains user model Url's
	 * 
	 * 
	 * Step 5 : Create UserEndpoint.java
	 *          Create PetEndpoint.java       } ---- CRUD method implementations
	 *          Create storeEndpoint.java
	 *          
	 * Step 6 :      Create Test cases
	 * 
	 * Step 7 : Create Data Driven Test (we need to Maintain data in Excel sheet under Test data folder)
	 *          We need to add dependecy    
	 *          Excel Utility file (Re usable methods to read and write from excel sheet)
	 *          DataProviders   (Calss)
	 *          
	 * Step 8 : Genrate Extent Reports (Extent reprorts Utilty class) 
	 *          Add Dependency
	 *          
	 * Step 9 : Add logs  
	 *          Add  Dependency   log4j
	 *          log4j.xml ---> src/test/resourse 
	 *          
	 *          
	 * Step  10 : Run you tests from pom.xml By adding         
	 *           Maven complier plugin 
	 *           maven sure fire plugin
	 *          
	 * Step 11: Run your Tests out Side Eclise that in from Cmd promnt  using (mvn clean) (mvn test)   
	 * 
	 * Step 12 : Comit your Code to local repositry (git)
	 *           push your code to remote repositry  (github)
	 *           Commands
	 *           git init (Will create local repositry)
	 *           git config --global user.name "Nagababu"
	 *           git config --global user.email "email.com"
	 *           git add -A
	 *           git commit -m "my message"
	 *           
	 *           ....
	 *           Create remote respostry
	 *           And copy url ->https://github.com/nagababu405/RestAssureredPetStore.git
	 *           
	 *           ....
	 *           Push the code to repositry 
	 *           git remote add orgin "url"   (Create connection)
	 *           git push -u origin master
	 *           
	 *           
	 *           
	 *           
	 *           
	 *           
	 *           
	 * 
	 * 
	 * 
	 * 
	 *                    
	 * 
	 */

}
