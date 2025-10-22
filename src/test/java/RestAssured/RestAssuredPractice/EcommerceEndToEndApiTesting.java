package RestAssured.RestAssuredPractice;
import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import pojoClasses.DeserializationPlaceOrder;
import pojoClasses.LoginPojoClass;
import pojoClasses.LoginResponsePojoClass;
import pojoClasses.OrderObjects;
import pojoClasses.PlaceOrderPojo;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import org.json.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;

import files.GoogleAPIRequestBody;


public class EcommerceEndToEndApiTesting {
	
	@Test
	public void validateEndToEndTesting() {
	RequestSpecification res = new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com").setContentType(ContentType.JSON).build();
	
	LoginPojoClass lpc = new LoginPojoClass();
	lpc.setUserEmail("mounikakilaru4@gmail.com");
	lpc.setUserPassword("Welcome@202");
	
	
	RequestSpecification reqForLogin = given().spec(res).body(lpc);
	ResponseSpecification resForLogin = new ResponseSpecBuilder().expectContentType(ContentType.JSON).expectStatusCode(200) .build();
	LoginResponsePojoClass lrpc=reqForLogin.when().post("api/ecom/auth/login").as(LoginResponsePojoClass.class);
	Assert.assertEquals(lrpc.getMessage(), "Login Successfully");
	
	String token = lrpc.getToken();
	String userId =lrpc.getUserId();
	System.out.println("********************************************************");
	
	RequestSpecification createProduct = new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com")
			.addHeader("authorization", token)
			.build();
	
	RequestSpecification createProductreq= given().spec(createProduct).param("productName", "PerfumesByFashion")
			.param("productAddedBy", userId)
			.param("productCategory", "fashion")
			.param("productSubCategory", "shirts")
			.param("productPrice", 11500)
			.param("productDescription","Addias Originals")
			.param("productFor", "women")
			.multiPart("productImage", new File("C:/Users/Vamsi/Downloads/product.png"));
	
	Response creteProductres= createProductreq.when().post("api/ecom/product/add-product");
	
	String productId =creteProductres.jsonPath().getString("productId");
	
	System.out.println(productId);
	
	
	System.out.println("****************************************************************");
	
	
	RequestSpecification placeOrder = new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com").setContentType(ContentType.JSON)
			.addHeader("authorization", token)
			.build();
	PlaceOrderPojo pop = new PlaceOrderPojo();
	OrderObjects Oobj = new OrderObjects();
	Oobj.setCountry("india");
	Oobj.setProductOrderedId(productId);
	List<OrderObjects> listobj = new ArrayList<>();
	listobj.add(Oobj);
	pop.setorder(listobj);
	
	RequestSpecification placeOrderReq = given().spec(placeOrder).body(pop);
	DeserializationPlaceOrder dpo= placeOrderReq.when().post("api/ecom/order/create-order").as(DeserializationPlaceOrder.class);
	List<String> orders = dpo.getOrders();
	String orderId =orders.get(0);
	System.out.println("order ids are"+ orders);
	Assert.assertTrue(dpo.getProductOrderId().contains(productId));
	
	
	
	
	System.out.println("*********************************************************");
	
	RequestSpecification reqgetorders = new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com").addHeader("authorization", token).build();
	
	String getOrdersRes=given().log().all().spec(reqgetorders).queryParam("id",orderId).get("api/ecom/order/get-orders-details").asString();
	System.out.println(getOrdersRes);
	JSONObject obj = new JSONObject(getOrdersRes);
	JSONObject dataObj=	obj.getJSONObject("data");
	System.out.println(dataObj.getString("productOrderedId"));
	System.out.println(dataObj.getString("productImage"));
	System.out.println(dataObj.get("orderBy"));
	
	
	
	System.out.println("**********************************************");
	
	RequestSpecification deletereq = new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com").addPathParam("id", productId)
			.addHeader("authorization", token).build();
	
	Response deleteres=given().spec(deletereq).when().delete("api/ecom/product/delete-product/{id}");
	String deleteresmsg=deleteres.jsonPath().getString("message");
	Assert.assertEquals(deleteresmsg,"Product Deleted Successfully");
	
	
	}
	

	
}
