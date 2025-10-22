package RestAssured.RestAssuredPractice;
import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import pojoClasses.GoogleApiParentPojo;
import pojoClasses.LocationObject;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import org.testng.Assert;
import org.testng.annotations.Test;

import files.GoogleAPIRequestBody;

public class Serialization {
	
	@Test
	public void validatePostRequest() throws IOException
	{
		String firstAddress="Guntur";
		//RestAssured.baseURI="https://rahulshettyacademy.com";
		GoogleApiParentPojo googlepojo=	new GoogleApiParentPojo();
		
		LocationObject location = new LocationObject();
		location.setLat(-38.383494);  // Use double values
		location.setLng(33.427362);   // Use double values
		googlepojo.setLocation(location);
				googlepojo.setAccuracy(500);
				googlepojo.setAddress("Narsaraopet");
				googlepojo.setLanguage("telugu");
				googlepojo.setName("bala tripura shop");
				googlepojo.setPhone_number("8956535353");
				googlepojo.setWebsite("https://rahulshettty.com//");
				String[] types = {"most popular","most rated"};
				List<String> typesList =Arrays.asList(types);
				googlepojo.setTypes(typesList);

				RequestSpecification reqs= new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com").addQueryParam("key", "qaclick123")
						.setContentType(ContentType.JSON).build();
				
				ResponseSpecification resspec = new ResponseSpecBuilder().expectStatusCode(200).expectContentType(ContentType.JSON).build();
						
	RequestSpecification request= given().spec(reqs).body(googlepojo);
				
	String response=request.when().post("maps/api/place/add/json")
		.then().spec(resspec).extract().response().asString();
	System.out.println("response is"+response);
	JsonPath js = new JsonPath(response);
String placeId=js.getString("place_id");
System.out.println("PLACE ID IS "+placeId);


		
	}

}
