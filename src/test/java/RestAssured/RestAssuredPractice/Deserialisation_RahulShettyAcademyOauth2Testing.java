package RestAssured.RestAssuredPractice;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import pojoClasses.Api;
import pojoClasses.RahulShettyParentPojo;
import pojoClasses.WebAutomation;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import org.testng.Assert;
import org.testng.annotations.Test;

public class Deserialisation_RahulShettyAcademyOauth2Testing {
	
	@Test
	public void oAuthTesting() {
		
		
		String res= given().log().all()
		.formParam("client_id", "692183103107-p0m7ent2hk7suguv4vq22hjcfhcr43pj.apps.googleusercontent.com")
		.formParam("client_secret", "erZOWM9g3UtwNRj340YYaK_W")
		.formParam("grant_type", "client_credentials")
		.formParam("scope", "trust")
		.when()
		.post("https://rahulshettyacademy.com/oauthapi/oauth2/resourceOwner/token")
		.then().statusCode(200).extract().response().asString();
		
		
		JsonPath js = new JsonPath (res);
		String accesstoken = js.getString("access_token");
		System.out.println("access token  is "+ accesstoken);
		
		
		
		RahulShettyParentPojo pj = given().log().all().queryParam("access_token", accesstoken)
		.when()
		.get("https://rahulshettyacademy.com/oauthapi/getCourseDetails")
		.as(RahulShettyParentPojo.class);
	
		System.out.println(pj.getExpertise());
		System.out.println(pj.getInstructor());
		
		
		List<Api> apiCourses= pj.getCourses().getApi();
		int countOfApiCourses =apiCourses.size();
		for(int i=0;i<countOfApiCourses;i++)
		{
			String courseTitle = apiCourses.get(i).getCourseTitle();
			
			if(courseTitle.equalsIgnoreCase("SoapUI Webservices testing"))
			{
				System.out.println("price of SoapUI Webservices testing" + apiCourses.get(i).getPrice());
			}
		}
		
		
		String[] actual = {"Selenium Webdriver Java",
				"Cypress",
				"Protractor"};
		
		List<WebAutomation> webautomationCourses= pj.getCourses().getWebAutomation();
		int countOfWebAutomationObjects = webautomationCourses.size();
		List<String> expected = new ArrayList<String>();
		for(int i=0;i<countOfWebAutomationObjects;i++)
		{
			expected.add(webautomationCourses.get(i).getCourseTitle());
			System.out.println(webautomationCourses.get(i).getCourseTitle());
		}
		
		List<String> actualList = Arrays.asList(actual);
		Assert.assertTrue(actualList.equals(expected));
		
		
		
		
		JsonPath js1 = given().log().all().queryParam("access_token", accesstoken)
				.when()
				.get("https://rahulshettyacademy.com/oauthapi/getCourseDetails").then().extract().jsonPath();
		     List<String> webAutomationCourseTtitles = js1.getList("courses.webAutomation.courseTitle");
		     
		     int webAutomationCount = js.getInt("courses.WebAutomation.size()");
		     for(int i=0;i<webAutomationCount;i++)
		     {
		    	 System.out.println(js1.getString("js.courses.webAutomation["+i+"].courseTitle"));
		     }
		     
		
		
		
		
		
		
		
		
		
		
	}

}
