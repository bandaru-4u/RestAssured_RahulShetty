package API;

import org.testng.Assert;

import io.restassured.path.json.JsonPath;

public class HandlingComplexJson {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		JsonPath jp = new JsonPath(PayLoad.ComplexPayLoad());

		// Print No of courses returned by API
		System.out.println(jp.getInt("courses.size()"));

		// Print purchase amount
		int purchaseAmount = jp.getInt("dashboard.purchaseAmount");
		System.out.println("Purchase Amount " + purchaseAmount);

		// Print title of first course
		System.out.println("Title of First Course " + jp.getString("courses[0].title"));

		// Print All Course Titles and their respective Prices
		int length = jp.getInt("courses.size()");
		for (int i = 0; i < length; i++) {
			System.out.println(jp.getString("courses[" + i + "].title") + " " + jp.getInt("courses[" + i + "].price"));
		}

		// Print Number of Copies sold by RPA course
		for (int i = 0; i < length; i++) {
			if (jp.getString("courses[" + i + "].title").equalsIgnoreCase("RPA")) {
				System.out.println("Number Of Copies Sold by RPA " + jp.getString("courses[" + i + "].copies"));
				break;
			}
		}

		//Verify if sum of all course Prices matches with Purchase Amount
		int totalPrice =0;
		for (int i = 0; i < length; i++) {
		totalPrice = totalPrice+(jp.getInt("courses["+i+"].price")*jp.getInt("courses[" + i + "].copies"));
		}
		Assert.assertEquals(purchaseAmount,totalPrice);
}
}