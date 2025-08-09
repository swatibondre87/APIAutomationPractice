package userManagement;

import static io.restassured.RestAssured.given;
import static org.testng.Assert.assertEquals;

import java.util.ArrayList;
import java.util.List;

import org.testng.annotations.Test;

import core.StatusCode;
import io.restassured.response.Response;
import pojo.CityRequest;
import pojo.PostRequestBody;

public class postUsersbyPOJOListOfObject {

    @Test
    public void validatePostWithPojoListObject() {

        List<String> listlanguage = new ArrayList<>();
        listlanguage.add("Java");
        listlanguage.add("Python");

        CityRequest cityRequest1 = new CityRequest();
        cityRequest1.setName("pune");
        cityRequest1.setTemperature("30");

        CityRequest cityRequest2 = new CityRequest();
        cityRequest2.setName("delhi");
        cityRequest2.setTemperature("40");

        List<CityRequest> cityRequests = new ArrayList<>();
        cityRequests.add(cityRequest1);
        cityRequests.add(cityRequest2);

        PostRequestBody postRequest = new PostRequestBody();
        postRequest.setJob("Automation tester");
        postRequest.setName("Swati");
        postRequest.setLanguages(listlanguage);
        postRequest.setCityRequestBody(cityRequests);

        Response response = given()
                .body(postRequest)
                .header("Content-type", "application/json")

                .when()
                .post("https://reqres.in/api/users?api_key=reqres-free-v1");

        assertEquals(response.statusCode(), StatusCode.CREATED.code);
        System.out.println("validatePostWithPojoListObject exeucted successfully");
        System.out.println(response.getBody().asString());
    }
}
