package RestAssured.RestAssuredPractice;



import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import files.LibraryApiRequestBody;
import io.restassured.RestAssured;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class LibraryApiTesting {
	
	
	



	@Test(dataProvider="booksData")
	public void addBook(String bookName, String isbn, int aisle , String author)
	{
		RestAssured.baseURI="https://rahulshettyacademy.com";
		
		String response =given().log().all().header("content-type","application/json").body(LibraryApiRequestBody.PostApiPayLoad(bookName, isbn, aisle, author))
		.when().post("Library/Addbook.php")
		.then().log().all().statusCode(200).extract().response().asString();
		System.out.println("Response is ---------" +response);
		
		JsonPath js = new JsonPath(response);
		String id=isbn+String.valueOf(aisle);
		SoftAssert softAssert = new SoftAssert();
		softAssert.assertEquals(js.getString("Msg"), "successfully added","Message validation failed");
		System.out.println("Actual Id is ----"+ id);
		softAssert.assertEquals(js.getString("ID"),id , "id validation failed" );
		  
		  
		  given().log().all().header("context-type","application/json").body(LibraryApiRequestBody.deleteApiPayLoad(js.getString("ID")))
		  .when().post("/Library/DeleteBook.php")
		  .then().log().all().statusCode(200);
		  
		  
		  softAssert.assertAll();
		  }
	
 
	
	
	@DataProvider(name ="booksData")
	public Object[][] TestData()
	{
		return new Object[][] {{"mounabook","mou",80,"kilaru"},{"vamslife","van",52,"krishna"}};
	}

}
