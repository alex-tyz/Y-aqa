package client;

import constants.Endpoints;
import io.qameta.allure.Step;
import io.restassured.response.ValidatableResponse;
import spec.Specifications;

import static io.restassured.RestAssured.given;

public class PublicResourcesClient {
    @Step("Получить публичный ресурс по public_key")
    public ValidatableResponse getPublicResource(String publicKey) {
        return given().spec(Specifications.requestSpec())
                .queryParam("public_key", publicKey)
                .when().get(Endpoints.PUBLIC).then();
    }
}
