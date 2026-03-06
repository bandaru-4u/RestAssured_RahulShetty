package API;

import org.testng.annotations.Test;

import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

@Test
public class OAuth2_ClientCredentials_Grant {

	public void testOAUTH2() {
		Response responseAuth = given()
				.formParam("client_id", "692183103107-p0m7ent2hk7suguv4vq22hjcfhcr43pj.apps.googleusercontent.com")
				.formParam("Client_Secret", "erZOWM9g3UtwNRj340YYaK_W").formParam("grant_type", "client_credentials")
				.formParam("scope", "trust")

				.when().post(" https://rahulshettyacademy.com/oauthapi/oauth2/resourceOwner/token");

		String accessToken = responseAuth.jsonPath().getString("access_token");

		Response response = given().queryParam("access_token", accessToken)

				.when().get("https://rahulshettyacademy.com/oauthapi/getCourseDetails");

		response.then().log().all();

	}

}
