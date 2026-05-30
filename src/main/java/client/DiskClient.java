package client;

import io.qameta.allure.Step;
import io.restassured.response.ValidatableResponse;
import spec.Specifications;

import static io.restassured.RestAssured.given;

public class DiskClient {
    @Step("Получить информацию о диске")
    public ValidatableResponse getDiskInfo() {
        return given().spec(Specifications.requestSpec())
                .when().get()
                .then();
    }
}
