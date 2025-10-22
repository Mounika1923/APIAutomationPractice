package RestAssured.RestAssuredPractice;
import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import org.testng.Assert;
import org.testng.annotations.Test;

import files.GoogleAPIRequestBody;

public class GoogleApiTesting {
	
	@Test
	public void validatePostRequest() throws IOException
	{
		String firstAddress="Guntur";
		RestAssured.baseURI="https://rahulshettyacademy.com";
	String response= given().queryParam("key","qaclick123").header("content-type","application/json")
			.body(new String(Files.readAllBytes(Paths.get("C:\\Users\\Vamsi\\RestAssuredPractice\\RestAssuredPractice\\src\\test\\java\\files\\payLoad.json"
					+ ""))))
		.when().post("maps/api/place/add/json")
		.then().statusCode(200).body("scope", equalTo("APP"))
		.header("Server", "Apache/2.4.52 (Ubuntu)").extract().response().asString();
	System.out.println("response is"+response);
	JsonPath js = new JsonPath(response);
String placeId=js.getString("place_id");
System.out.println("PLACE ID IS "+placeId);

//System.out.println("***************************************************************************************************************");
//String secondAddress="kakinada";
//given().log().all().queryParam("key", "qaclick123").header("conteny-type","application/json").body(GoogleAPIRequestBody.addressUpdatebody(placeId,secondAddress))
//.when().put("maps/api/place/update/json")
//.then().log().all().body("msg", equalTo("Address successfully updated"));
//
//System.out.println("***************************************************************************************************************");
//
//
//String responseAfterUpdation =given().log().all().queryParam("key", "qaclick123").queryParam("place_id",placeId)
//.when().get("maps/api/place/get/json").then().log().all().statusCode(200)
//.extract().response().asString();
//System.out.println("RESPONSE AFTER UPDATION IS "+responseAfterUpdation);
//JsonPath getMethodPath = new JsonPath(responseAfterUpdation);
//String updateAddress=getMethodPath.get("address");
//Assert.assertEquals(updateAddress, secondAddress);

		
	}

}
