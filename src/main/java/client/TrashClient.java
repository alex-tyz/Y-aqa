package client;

import constants.Endpoints;
import io.qameta.allure.Step;
import io.restassured.response.ValidatableResponse;
import spec.Specifications;

import static io.restassured.RestAssured.given;

public class TrashClient {
    @Step("Получить содержимое корзины")
    public ValidatableResponse getTrash() {
        return given().spec(Specifications.requestSpec())
                .when().get(Endpoints.TRASH).then();
    }
    @Step("Восстановить из корзины: {path}")
    public ValidatableResponse restore(String path) {
        return given().spec(Specifications.requestSpec())
                .queryParam("path", path)
                .when().put(Endpoints.TRASH_RESTORE).then();
    }
    @Step("Очистить корзину")
    public ValidatableResponse clear() {
        return given().spec(Specifications.requestSpec())
                .when().delete(Endpoints.TRASH).then();
    }
}
