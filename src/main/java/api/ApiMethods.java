package api;

import io.restassured.response.ValidatableResponse;
import org.json.simple.JSONObject;
import org.junit.jupiter.api.Assertions;
import util.ApplProps;

import static io.restassured.RestAssured.given;

public class ApiMethods {
    String url = ApplProps.get("appl.protocol") + ApplProps.get("appl.stend");
    String token = "";

    public boolean importParam(String nameParam) {
        ValidatableResponse response = given()
            .baseUri(url)
            .log().uri()
            .header("Authorization", "Bearer " + this.token)
            .header("ContentType", "application/json")
            .queryParam("name", nameParam)
            .queryParam("uid", "12345678")
            .when()
            .get("/scenario/import_param")
            .then()
            .log().body();

        Assertions.assertEquals(200, response.extract().statusCode(), "Ошибка ...");

        String nameVarTest = response.extract().body().jsonPath().get("data.name").toString();
        return true;
    }

    public boolean exportParam(String nameParam, String valueParam){

        JSONObject requestBody = new JSONObject();
        requestBody.put("name", nameParam);
        requestBody.put("value", valueParam);

        ValidatableResponse response = given()
            .baseUri(url)
            .log().uri()
            .header("Authorization", "Bearer " + this.token)
            .header("ContentType", "application/json")
            .body(requestBody.toString())
            .when()
            .post("/scenario/export_param")
            .then()
            .log().body();


        Assertions.assertEquals(201, response.extract().statusCode(), "Ошибка ...");
        String nameVarTest = response.extract().body().jsonPath().get("data.name").toString();

        return true;
    }
}
