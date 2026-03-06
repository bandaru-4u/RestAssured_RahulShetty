package API;

import static io.restassured.RestAssured.given;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;


public class DynamicJson {
	
	@Test(dataProvider="BooksData")
	public void addBook()
	{
		Response response  = given()
		.baseUri("http://216.10.245.166")
		.header("Content-Type", "application/json")
		.body(PayLoad.addBook())
		
		.when()
		.post("/Library/Addbook.php");
		
		response.then()
		.assertThat().statusCode(200);
		
		JsonPath jp= new JsonPath(response.asString());
		String id = jp.get("ID");
System.out.println(id);		
		
	}

	@DataProvider(name="BooksData")
	public Object[][] geData()
	{
		Object[][] data = new Object[2][1];
		
		return data;
	}
	
}
