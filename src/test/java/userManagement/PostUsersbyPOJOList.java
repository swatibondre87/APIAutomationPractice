package userManagement;

import core.StatusCode;
import io.restassured.response.Response;
import org.testng.annotations.Test;
import pojo.PostRequestBody;

import java.util.ArrayList;
import java.util.List;

import static io.restassured.RestAssured.given;
import static org.testng.Assert.assertEquals;

public class PostUsersbyPOJOList {


    @Test
    public void validatePostWithPojoList(){

        List<String> listLanguage = new ArrayList<>();
        listLanguage.add("Java");
        listLanguage.add("Python");

        PostRequestBody postRequest = new PostRequestBody();
        postRequest.setJob("Automation tester");
        postRequest.setName("Swati");
        postRequest.setLanguages(listLanguage);

        Response response = given()
                .body(postRequest)
                .header("Content-type", "application/json")
                .when()
                .post("https://reqres.in/api/users?api_key=reqres-free-v1");

        assertEquals(response.getStatusCode(), StatusCode.CREATED.code);
        System.out.println("validatePostWithPojoList exeucted successfully");
        System.out.println(response.getBody().asString());

    }
}
