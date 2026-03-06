package API;

import static io.restassured.RestAssured.given;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

public class DeSerializationOfComplexJsonUsingJsonPath {

	@Test
	public void jsonResponseApproach1() {

		String[] webAutomationCourseTitles = { "SeleniumWebDriverJava", "Cypress", "Playwight" };
		List<String> al = new ArrayList<String>();
		Response response = given().baseUri("http://localhost:3000")

				.when().get("/profile");

		JsonPath jp = new JsonPath(response.asString());

		// Print price of SoapUI
		int price = jp.getInt("courses.api.find{it.courseTitle=='SoapUI'}.price");
		System.out.println(price);

		// Print all courses in WebAutomation
		List<String> courseTitles = jp.getList("courses.webautomation.courseTitle");
		courseTitles.forEach(s->System.out.println(s));
		
		 // Compare for values in WebAutomation List<String> expectedList =
		 al=Arrays.asList(webAutomationCourseTitles);
		 Assert.assertTrue(al.equals(courseTitles));
		
	}

}
