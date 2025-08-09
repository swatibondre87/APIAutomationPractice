package userManagement;

import core.BaseTest;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import utils.ExtentReport;

import static io.restassured.RestAssured.given;
import static org.testng.Assert.assertEquals;


public class getErgast extends BaseTest {

    @Test(description = "Validate the status code for GET users endpoint", groups= "RegressionSuite")
    public void validateResponseBodyGetPathParam() {

        ExtentReport.logInfo("validateResponseBodyGetPathParam");


        String raceSeasonValue = "2024";
        Response response = given()
                .pathParam("season", raceSeasonValue)
                .when()
                .get("http://ergast.com/api/f1/{season}/circuits.json"); //RestAssured


        int actualStatusCode = response.statusCode();  //RestAssured
        assertEquals(actualStatusCode, 200); //Testng
        System.out.println(response.body().asString());
        System.out.println("validateResponseBodyGetPathParam executed successfully");


    }
}
