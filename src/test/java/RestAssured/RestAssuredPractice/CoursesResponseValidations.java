package RestAssured.RestAssuredPractice;

import org.testng.Assert;
import org.testng.annotations.Test;

import files.MockResponses;
import io.restassured.path.json.JsonPath;

public class CoursesResponseValidations {
	
	@Test
	public void mockTestCases() {
JsonPath js = new JsonPath(MockResponses.mockCourseResponse());
int count=	js.getInt("courses.size()");
System.out.println("count is-------------" +count);

int purchaseAmount =js.getInt("dashboard.purchaseAmount");
System.out.println("purchase Amount is ---------------- "+  purchaseAmount);

String title =js.getString("courses[0].title");
System.out.println("first course title is -------------"+ title);


for(int i=0;i<count ;i++)
{
	
	System.out.println(js.getString("courses["+i+"].title") +"--------------------"+ js.getInt("courses["+i+"].price"));
}


for(int i=0;i<count;i++)
{
	
	String title1 = js.getString("courses["+i+"].title");
	if(title1.equalsIgnoreCase("RPA"))
	{
		System.out.println("number of copies of RPA is  -----"+js.getInt("courses["+i+"].copies"));
		break;
	}
	
}


int totalsum=0;
for(int i=0;i<count;i++)
{
	totalsum+=(js.getInt("courses["+i+"].copies")*js.getInt("courses["+i+"].price"));
	
}
System.out.println("total sum is----------"+totalsum);
Assert.assertEquals(totalsum, js.getInt("dashboard.purchaseAmount"));



	}
}
