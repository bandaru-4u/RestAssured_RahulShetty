package API;

import java.util.ArrayList;
import java.util.List;

import org.testng.annotations.Test;

import POJO.API;
import POJO.Courses;
import POJO.GetCourses;
import POJO.Mobile;
import POJO.WebAutomation;

import com.fasterxml.jackson.databind.ObjectMapper;

public class SerializationOfComplexJson {

	private String url = "url";
	private String services = "services";
	private String expertise ="expertise";
	private String linkedIn = "linkedIn";
	private String instructor = "instructor";
	private String apicourseTitle="courseTitle";
	private int apiprice=10;
	private String wacourseTitle="wacourseTitle";
	private int waprice=20;
	private String mobilecourseTitle="mobilecourseTitle";
	private int mobileprice=30;
	
	@Test
	public void serialize() throws Exception
	{
	GetCourses gc =new GetCourses();
	Courses c =new Courses();
	
	List<API> apiList= new ArrayList<API>();
	List<Mobile> mobileList= new ArrayList<Mobile>();
	List<WebAutomation> waList= new ArrayList<WebAutomation>();
	
	Mobile mobile = new Mobile();
	WebAutomation wa= new WebAutomation();
	API api = new API();	
	
	api.setCourseTitle(apicourseTitle);
	api.setPrice(apiprice);

	wa.setCourseTitle(wacourseTitle);
	wa.setPrice(waprice);

	mobile.setCourseTitle(mobilecourseTitle);
	mobile.setPrice(mobileprice);

	// add items to lists
	apiList.add(api);
	waList.add(wa);
	mobileList.add(mobile);

	// set top-level fields (use correct setters)
	gc.setUrl(url);
	gc.setServices(services);
	gc.setExpertise(expertise);
	gc.setLinkedin(linkedIn);
	gc.setInstructor(instructor);
	
	// set course lists into Courses object
	c.setApi(apiList);
	c.setMobile(mobileList);
	c.setWebautomation(waList);
	
	gc.setCourses(c);
	
	// serialize to JSON using Jackson
	ObjectMapper mapper = new ObjectMapper();
	String json = mapper.writerWithDefaultPrettyPrinter().writeValueAsString(gc);
	System.out.println(json);
	
	}
}