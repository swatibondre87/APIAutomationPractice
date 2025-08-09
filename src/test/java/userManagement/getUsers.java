package userManagement;

import core.BaseTest;
import core.StatusCode;
import io.restassured.RestAssured;
import io.restassured.http.*;
import io.restassured.response.Response;
import org.json.simple.JSONArray;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import utils.*;

import java.io.IOException;
import java.text.ParseException;
import java.util.*;


import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;

import static io.restassured.RestAssured.given;
import static org.testng.Assert.assertEquals;
import static utils.JsonReader.getJsonArray;

public class getUsers extends BaseTest {


    SoftAssertionUtil softAssertion= new SoftAssertionUtil();

    @Test
    public void getUserData(){

                given().
                when().
                get("https://reqres.in/api/users?page=2&api_key=reqres-free-v1").
                then().
                assertThat().
                statusCode(200);
    }


    @Test
    public void validateGetResponseBody() {
        // Set base URI for the API
        RestAssured.baseURI = "https://jsonplaceholder.typicode.com";

        // Send a GET request and store the response in a variable
                given()
                .when()
                .get("/todos/1")

                .then()
                        .assertThat()
                        .statusCode(200)
                        .body(not(emptyString()))
                        .body("title", equalTo("delectus aut autem"))
                       .body("userId", equalTo(1));
    }


    @Test
    public void validateResponseHasItems() {
        // Set base URI for the API
        RestAssured.baseURI = "https://jsonplaceholder.typicode.com";

        // Send a GET request and store the response in a variable
        Response response = given()
                .when()
                .get("/posts")
                .then()
                .extract()
                .response();

        // Use Hamcrest to check that the response body contains specific items
        assertThat(response.jsonPath().getList("title"), hasItems("sunt aut facere repellat provident occaecati excepturi optio reprehenderit", "qui est esse"));
    }

    @Test
    public void validateResponseHasSize() {
        // Set base URI for the API
        RestAssured.baseURI = "https://jsonplaceholder.typicode.com";

        // Send a GET request and store the response in a variable
        Response response = given()
                .when()
                .get("/comments")
                .then()
                .extract()
                .response();

        // Use Hamcrest to check that the response body has a specific size
        assertThat(response.jsonPath().getList(""), hasSize(500));
    }

    @Test
    public void validateListContainsItems() {
        // Set base URI for the API
        RestAssured.baseURI = "https://jsonplaceholder.typicode.com";

        // Send a GET request and store the response in a variable
        Response response = given()
                .when()
                .get("/users")
                .then()
                .extract()
                .response();

        // Use Hamcrest to check that the response body contains specific items
        List<String> expectedNames = Arrays.asList("Leanne Graham", "Ervin Howell", "Clementine Bauch");
        assertThat(response.jsonPath().getList("name"), hasItems(expectedNames.toArray(new String[0])));
    }


    @Test
    public void testGetUsersWithQueryParameters() {
        RestAssured.baseURI = "https://reqres.in/api";

        Response response = given()
                .queryParam("page", 2)
                .when()
                .get("/users?api_key=reqres-free-v1")
                .then()
                .statusCode(200)
                .extract()
                .response();

//        // Assert that the response contains 6 users
//        response.then().body("data", hasSize(6));

        // Assert that the first user in the list has the correct values
        response.then().body("data[0].id", is(7));
        response.then().body("data[0].email", is("michael.lawson@reqres.in"));
        response.then().body("data[0].first_name", is("Michael"));
        response.then().body("data[0].last_name", is("Lawson"));
        response.then().body("data[0].avatar", is("https://reqres.in/img/faces/7-image.jpg"));
    }


    @Test()
    public void validateStatusCodeGetUser(){
        System.out.println("*****************");


        Response resp =
                given()
                        .queryParam("page", 2)
                .when()
                        .get("https://reqres.in/api/users?page=2&api_key=reqres-free-v1"); //RestAssured


        int actualStatusCode = resp.statusCode();  //RestAssured
        assertEquals(actualStatusCode, 200); //Testng
    }

    @Test
    public void testGetUsersWithMultipleQueryParams() {
        Response response =
                given()
                        .queryParam("page", 2)
                        .queryParam("per_page", 3)
                        .queryParam("rtqsdr", 4)
                        .when()
                        .get("https://reqres.in/api/users?api_key=reqres-free-v1")
                        .then()
                        .statusCode(200)
                        .extract()
                        .response();
    }


//    @Test()
//    public void validateResponseBodyGetPathParam() {
//
//
//        String raceSeasonValue = "2017";
//        Response resp = given().pathParam("raceSeason", raceSeasonValue)
//                .when()
//                .get("http://ergast.com/api/f1/{raceSeason}/circuits.json"); //RestAssured
//
//
//        int actualStatusCode = resp.statusCode();  //RestAssured
//        assertEquals(actualStatusCode, 200); //Testng
//        System.out.println(resp.body().asString());
//    }
    @Test
    public void testCreateUserWithFormParam() {
        Response response = given()
                .contentType("application/x-www-form-urlencoded")
                .formParam("name", "John Doe")
                .formParam("job", "Developer")
                .when()
                .post("https://reqres.in/api/users?api_key=reqres-free-v1")
                .then()
                .statusCode(201)
                .extract()
                .response();

        // Assert that the response contains the correct name and job values
        response.then().body("name", equalTo("John Doe"));
        response.then().body("job", equalTo("Developer"));
    }

    @Test
    public void testGetUserListWithHeader() {
        given()
                .header("Content-Type","application/json")
                .when()
                .get("https://reqres.in/api/users?page=2&api_key=reqres-free-v1")
                .then()
                .statusCode(200);
        System.out.println("testGetUserListWithHeader Executed Successfully");
    }


    @Test
    public void testWithTwoHeaders() {
        given()
                .header("Authorization", "bearer ywtefdu13tx4fdub1t3ygdxuy3gnx1iuwdheni1u3y4gfuy1t3bx")
                .header("Content-Type", "application/json")
                .when()
                .get("https://reqres.in/api/users?page=2&api_key=reqres-free-v1")
                .then()
                .statusCode(200);
        System.out.println("testWithTwoHeaders Executed Successfully");
    }

    @Test
    public void testTwoHeadersWithMAp(){

        // Create a Map to hold headers
        Map<String, String> headers = new HashMap<>();
        headers.put("Content-Type", "application/json");
        headers.put("Authorization", "Bearer ywtefdu13tx4fdub1t3ygdxuy3gnx1iuwdheni1u3y4gfuy1t3bx");

        // Send a GET request with headers
        given()
                .headers(headers)
                .when()
                .get("https://reqres.in/api/users?page=2&api_key=reqres-free-v1")
                .then()
                .statusCode(200);
        System.out.println("testTwoHeadersWithMAp Executed Successfully");

    }

    @Test
    public void testFetchHeaders() {
        Response response = given()
                .when()
                .get("https://reqres.in/api/users?page=2&api_key=reqres-free-v1")
                .then()
                .extract().response();

        Headers headers = response.getHeaders();
        //if you want to print all headers then comment 244,246,247
        for (Header h : headers) {
            if (h.getName().contains("Server")) {
                System.out.println(h.getName() + " : " + h.getValue());
                assertEquals(h.getValue(), "cloudflare");
                System.out.println("testFetchHeaders Executed Successfully");
            }
        }
    }

    @Test
    public void testUseCookies() {
        Cookie cookies = new Cookie.Builder("cookieKey1", "cookieValue1")
                .setComment("using cookie key")
                .build();

        given()
                .cookie(cookies)
                //	.cookie("cookieKey1","cookieValue1")
                //	.cookie("cookieKey2", "cookieValue2")
                .when()
                .get("https://reqres.in/api/users?page=2?api_key=reqres-free-v1")
                .then();
        //	.statusCode(200);


        System.out.println("testUseCookies Executed Successfully");


    }

    @Test
    public void testFetchCookies() {
        Response response = given()
                .when()
                .get("https://reqres.in/api/users?page=2&api_key=reqres-free-v1")
                .then()
                .extract().response();

        Map<String, String> cookies = response.getCookies();
        Cookies cookies1 = response.getDetailedCookies();

        //Task
        for(Cookie c: cookies1 ) {
            if(c.getName().contains("server")) {
                assertEquals(c.getValue(), "cloudflare");
                System.out.println("testFetchCookies Executed Successfully");

            }
        }

      //  cookies1.getValue("server");
    //    assertEquals(cookies1.getValue("server"), "cloudflare");
     //   assertThat(cookies, hasKey("JSESSIONID"));
     //   assertThat(cookies, hasValue("ABCDEF123456"));
    }


    @Test()
    public void validateResponseBodyGetBasicAuth() {

        Response resp = given()
                .auth()
                .basic("postman", "password")
                .when()
                .get("https://postman-echo.com/basic-auth"); //RestAssured

        int actualStatusCode = resp.statusCode();  //RestAssured
        assertEquals(actualStatusCode,  StatusCode.SUCCESS.code); //Testng
        System.out.println(resp.body().asString());

    }

    @Test(description = "Validate the status code for GET users endpoint")
    public void validateResponseBodyGetDigestAuth() {

        Response resp = given()
                .auth()
                .digest("postman", "password")
                .when()
                .get("https://postman-echo.com/digest-auth"); //RestAssured

        int actualStatusCode = resp.statusCode();  //RestAssured
        assertEquals(actualStatusCode, 200); //Testng
        System.out.println(resp.body().asString());
    }

    @Test(groups = {"SmokeSuite", "RegressionSuite"})
    public void verifyStatusCodeDelete() {
        ExtentReport.logInfo("verifyStatusCodeDelete");

        Response resp = given()
                        .delete("https://reqres.in/api/users/2?api_key=reqres-free-v1");
        assertEquals(resp.getStatusCode(), StatusCode.NO_CONTENT.code);
        System.out.println("verifyStatusCodeDelete executed successfully");


    }


    @Test(description = "Validate the status code for GET users endpoint")
    public void validateWithTestDataFromJson() throws Exception {
        String username = JsonReader.getTestData("username");
        String password = JsonReader.getTestData("password");
        System.out.println("username from json is: " + username + " password from json is: " + password);

        Response resp = given()
                .auth()
                .basic(username, password)
                //	.basic(JsonReader.getTestData("username"), JsonReader.getTestData("password"))
                .when()
                .get("https://postman-echo.com/basic-auth"); //RestAssured

        int actualStatusCode = resp.statusCode();  //RestAssured
        assertEquals(actualStatusCode, 200); //Testng
        System.out.println("validateWithTestDataFromJson executed successfully");

    }

    @Test(groups = "RegressionSuite")
    public void validateWithDataFromPropertiesFile(){
        ExtentReport.logInfo("validateWithDataFromPropertiesFile");

        String server = PropertyReader.propertyReader("config.properties", "serverAddress");

        System.out.println("Server Address is: " + server);
        Response resp =
                given()
                        .queryParam("page", 2)
                        .when()
                        .get(server); //RestAssured


        int actualStatusCode = resp.statusCode();  //RestAssured
        assertEquals(actualStatusCode, 200); //Testng
        System.out.println("validateWithDataFromPropertiesFile exeucted successfully");
    }


    @Test
    public void validateFromProperties_TestData() throws Exception{
        String server = PropertyReader.propertyReader("config.properties", "server");
        String endpoint = JsonReader.getTestData("endpoint");
        String URL = server + endpoint;

        System.out.println("URL is: " + URL);
        Response resp =
                given()
                        .queryParam("page", 2)
                        .when()
                        .get(URL); //RestAssured


        int actualStatusCode = resp.statusCode();  //RestAssured
        assertEquals(actualStatusCode, 200); //Testng
        System.out.println("validateFromProperties_TestData exeucted successfully. " +URL);
    }

    @Test
    public void hardAssertion(){
        System.out.println("hardAssert");
        Assert.assertTrue(false);
        System.out.println("hardAssert");
    }

    @Test
    public void softAssertion(){

        System.out.println("softAssert1");
        SoftAssertionUtilSingleton.assertTrue(false, "");
        System.out.println("softAssert2");
        SoftAssertionUtilSingleton.assertTrue(true, "");
        SoftAssertionUtilSingleton.assertAll();

//        SoftAssertionUtilSingleton.assertTrue(false, "");
//        System.out.println("softAssert1");
//        SoftAssertionUtilSingleton.assertTrue(true, "");
//        System.out.println("softAssert2");
//        SoftAssertionUtilSingleton.assertTrue(false, "");
//        System.out.println("softAssert3");
//
//        SoftAssertionUtilSingleton.assertAll();

    }

    @Test
    public void validateWithSoftAssertUtil() {


        RestAssured.baseURI = "https://reqres.in/api";

        Response response = given()
                .queryParam("page", 2)
                .when()
                .get("/users?api_key=reqres-free-v1")
                .then()
                .statusCode(StatusCode.SUCCESS.code)
                .extract()
                .response();

        // Assert that the response contains 6 users
        response.then().body("data", hasSize(6));
        SoftAssertionUtilSingleton.assertEquals(response.getStatusCode(), StatusCode.SUCCESS.code, "Status code is not 200");
        SoftAssertionUtilSingleton.assertAll();
        System.out.println("validateWithSoftAssertUtil executed successfully");

    }

    @DataProvider(name = "testdata")
    public Object[][] testData() {
        return new Object[][] {
                {"1", "John"},
                {"2", "Jane"},
                {"3", "Bob"}
        };
    }

    //Test script
    @Test(dataProvider = "testdata")
    @Parameters({"id", "name"})
    public void testEndpoint(String id, String name) {
        given()
                .queryParam("id", id)
                .queryParam("name", name)
                .when()
                .get("https://reqres.in/api/users?api_key=reqres-free-v1")
                .then()
                .statusCode(200);
    }


    @Test
    public void Test() throws Exception {
        JsonReader.getJsonArrayData("languages", 0);
        JSONArray jsonArray = getJsonArray("contact");
        Iterator<String> iterator = jsonArray.iterator();
        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }
    }

}

