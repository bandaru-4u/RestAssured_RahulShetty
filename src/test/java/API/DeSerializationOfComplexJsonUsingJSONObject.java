package API;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.json.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;

import POJO.GetCourses;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class DeSerializationOfComplexJsonUsingJSONObject {

	@Test
	public void jsonResponseApproach1() {

		String[] webAutomationCourseTitles = { "SeleniumWebDriverJava", "Cypress", "Playwight" };
		ArrayList<String> al = new ArrayList<String>();
		Response response = given().baseUri("http://localhost:3000")

				.when().get("/profile");

		JSONObject jo = new JSONObject(response.asString()); // converting response to json object

		// Print price of SoapUI
		int jsonArrayAPI = jo.getJSONObject("courses").getJSONArray("api").length();

		for (int i = 0; i < jsonArrayAPI; i++) {
			String courseTitle = jo.getJSONObject("courses").getJSONArray("api").getJSONObject(i)
					.getString("courseTitle");
			if (courseTitle.equalsIgnoreCase("soapui"))
				System.out.println(jo.getJSONObject("courses").getJSONArray("api").getJSONObject(i).getInt("price"));

		}

		// Print all courses in WebAutomation
		int jsonArrayWebautomation = jo.getJSONObject("courses").getJSONArray("webautomation").length();

		for (int i = 0; i < jsonArrayWebautomation; i++)
			al.add(jo.getJSONObject("courses").getJSONArray("webautomation").getJSONObject(i).getString("courseTitle"));

		al.forEach(s -> System.out.println(s));

			//Compare for values in WebAutomation
		List<String> expectedList = Arrays.asList(webAutomationCourseTitles);
		Assert.assertTrue(al.equals(expectedList));
	}

}
