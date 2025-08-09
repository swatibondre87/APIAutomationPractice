package userManagement;

import core.StatusCode;
import io.restassured.response.Response;
import org.testng.annotations.Test;
import pojo.PostRequestBody;

import static io.restassured.RestAssured.given;
import static org.testng.Assert.assertEquals;

public class PostUsersbyPOJO {

    @Test
        public void validatePostWithPojo(){
        PostRequestBody postRequest = new PostRequestBody();
        postRequest.setJob("Automation tester");
        postRequest.setName("Swati");

        Response response = given()
                .body(postRequest)
                .header("Content-type", "application/json")
                .when()
                .post("https://reqres.in/api/users?api_key=reqres-free-v1");

        assertEquals(response.getStatusCode(), StatusCode.CREATED.code);
        System.out.println("validatePostWithPojo exeucted successfully");
        System.out.println(response.getBody().asString());

    }

    @Test
    public void validatePutWithPojo() {

        PostRequestBody putRequest = new PostRequestBody();
        putRequest.setName("Swati Bondre");
        putRequest.setJob("Automation tester Lead");


        Response response = given()
                .body(putRequest)
                .header("Content-type", "application/json")
                .when()
                .put("https://reqres.in/api/users/2?api_key=reqres-free-v1");

        assertEquals(response.getStatusCode(), StatusCode.SUCCESS.code);
        System.out.println("validatePutWithPojo exeucted successfully");
        System.out.println(response.getBody().asString());
    }

    @Test
    public void validatePatchWithPojo() {

        PostRequestBody patchRequest = new PostRequestBody();
        patchRequest.setJob("Automation Test Leader SDET");

        Response response = given()
                .body(patchRequest)
                .header("Content-type", "application/json")
                .when()
                .patch("https://reqres.in/api/users/2?api_key=reqres-free-v1");

        assertEquals(response.getStatusCode(), StatusCode.SUCCESS.code);
        System.out.println("validatePatchWithPojo exeucted successfully");
        System.out.println(response.getBody().asString());
    }




}
