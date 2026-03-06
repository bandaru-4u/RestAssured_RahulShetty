package API;

import static io.restassured.RestAssured.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.testng.Assert;
import org.testng.annotations.Test;
import POJO.API;

import POJO.GetCourses;
import POJO.WebAutomation;
import io.restassured.response.Response;

public class DeSerializationOfComplexJsonUsingPOGO {
	
	@Test
	public void validateNestedJson()
	{
		String[] webAutomationCourseTitles = {"SeleniumWebDriverJava","Cypress","Playwight"};
		
	GetCourses gc=	given()
		.baseUri("http://localhost:3000")
		
		.when()
		.get("/profile").as(GetCourses.class);
		

		System.out.println(gc.getLinkedin());
		System.out.println(gc.getInstructor());
		gc.getCourses().getApi().get(1).getCourseTitle();
		
		//Print price of SoapUI
		List<API> apiCourses = gc.getCourses().getApi();
		int price = 0;
		for(int i=0;i<apiCourses.size();i++)
		{
			if(apiCourses.get(i).getCourseTitle().equalsIgnoreCase("SoapUI"))
			{
				price = apiCourses.get(i).getPrice();
				break;
			}
		}
		System.out.println("Price is "+price);
		
		//Print all courses in WebAutomation
		List<WebAutomation> webAutomationCourses=gc.getCourses().getWebautomation();		
		webAutomationCourses.forEach(w->System.out.println(w.getCourseTitle()));
		
		
		//Compare for values in WebAutomation
		ArrayList<String> actualList = new ArrayList<String>();
		webAutomationCourses.forEach(w-> actualList.add(w.getCourseTitle()));
		List<String> expectedList =Arrays.asList(webAutomationCourseTitles);
		Assert.assertTrue(actualList.equals(expectedList));		

	}

}
