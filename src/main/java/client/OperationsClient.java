package client;

import constants.Endpoints;
import io.qameta.allure.Step;
import io.restassured.response.ValidatableResponse;
import spec.Specifications;

import static io.restassured.RestAssured.given;

public class OperationsClient {
    @Step("Получить статус операции: {operationId}")
    public ValidatableResponse getOperationStatus(String operationId) {
        return given().spec(Specifications.requestSpec())
                .when().get(Endpoints.OPERATIONS + "/" + operationId).then();
    }
}
