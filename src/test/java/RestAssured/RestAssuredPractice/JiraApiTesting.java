package RestAssured.RestAssuredPractice;
import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import org.testng.Assert;
import org.testng.annotations.Test;


public class JiraApiTesting {
	
	@Test
	public void creationOfIssueAndAttachments()
	{
		RestAssured.baseURI="https://mounikakilaru4.atlassian.net";
		
		Response res=given().log().all().header("Content-Type","application/json").header("Authorization","Basic bW91bmlrYWtpbGFydTRAZ21haWwuY29tOkFUQVRUM3hGZkdGMDZpd1FlUnBBdDVVX2xycURxNXdOTXVBWEplc1YwdlBScHVvV0RteTEyby13cmcyQnlpLXpWXzJ1Mm9wUXFTNE9MMGNwRk9tRVNlZlVhV213TFpxdUg1dHZaU2ZjT2JreWVPdDlzNkNLRTJhdVIyMG9QZUU3LXdLcWZyQUd1WGlubjZncDVtR09vZDZkQ095cEpoVDZDQTY2bFBWdzVKa1czZVNPVWRieWR0TT1BODY2RDRFQQ==")
		.body("{\r\n"
				+ "    \"fields\": {\r\n"
				+ "       \"project\":\r\n"
				+ "       {\r\n"
				+ "          \"key\": \"MOUN\"\r\n"
				+ "       },\r\n"
				+ "       \"summary\": \"attachment3 functionality is not working\",\r\n"
				+ "       \"issuetype\": {\r\n"
				+ "          \"name\": \"Bug\"\r\n"
				+ "       }\r\n"
				+ "   }\r\n"
				+ "}")
		.when().post("rest/api/3/issue");
		System.out.println(res.getContentType());
		System.out.println(res.getStatusCode());
		System.out.println(res.getBody().asString());
		
		JsonPath js = new JsonPath(res.getBody().asString());
		String id =js.getString("id");
		File jsonFile = new File("C:\\Users\\Vamsi\\payLoad.json.txt");
		String res1=given().log().all()
		.pathParam("key", id)
		.header("X-Atlassian-Token","no-check")
		.header("Authorization","Basic bW91bmlrYWtpbGFydTRAZ21haWwuY29tOkFUQVRUM3hGZkdGMDZpd1FlUnBBdDVVX2xycURxNXdOTXVBWEplc1YwdlBScHVvV0RteTEyby13cmcyQnlpLXpWXzJ1Mm9wUXFTNE9MMGNwRk9tRVNlZlVhV213TFpxdUg1dHZaU2ZjT2JreWVPdDlzNkNLRTJhdVIyMG9QZUU3LXdLcWZyQUd1WGlubjZncDVtR09vZDZkQ095cEpoVDZDQTY2bFBWdzVKa1czZVNPVWRieWR0TT1BODY2RDRFQQ==")
		.multiPart("file",jsonFile)
		.when().post("rest/api/3/issue/{key}/attachments")
		.then().log().all().statusCode(200).extract().response().asString();
		System.out.println(res1);
		
		
		
	String issueres=	given().log().all().pathParam("key", id)
		.header("Authorization","Basic \r\n"
				+ "bW91bmlrYWtpbGFydTRAZ21haWwuY29tOkFUQVRUM3hGZkdGMDZpd1FlUnBBdDVVX2xycURxNXdOTXVBWEplc1YwdlBScHVvV0RteTEyby13cmcyQnlpLXpWXzJ1Mm9wUXFTNE9MMGNwRk9tRVNlZlVhV213TFpxdUg1dHZaU2ZjT2JreWVPdDlzNkNLRTJhdVIyMG9QZUU3LXdLcWZyQUd1WGlubjZncDVtR09vZDZkQ095cEpoVDZDQTY2bFBWdzVKa1czZVNPVWRieWR0TT1BODY2RDRFQQ==")
		.when().get("rest/api/3/issue/{key}")
		.then().statusCode(200).extract().response().asString();
	JsonPath attachresponse = new JsonPath(issueres);
	System.out.println("Response is "+ issueres);
	System.out.println(attachresponse.getString("[0].id"));
	System.out.println(attachresponse.getString("[0].filename"));
	System.out.println(attachresponse.getString("[0].content"));
		
		
	}

}
