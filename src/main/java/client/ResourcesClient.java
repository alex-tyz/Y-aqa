package client;

import config.Config;
import constants.Endpoints;
import io.qameta.allure.Step;
import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.response.ValidatableResponse;
import model.ResourcePatch;
import spec.Specifications;

import static io.restassured.RestAssured.given;

public class ResourcesClient {
    @Step("Получить ресурс: {path}")
    public ValidatableResponse getResource(String path) {
        return given().spec(Specifications.requestSpec())
                .queryParam("path",path)
                .when().get(Endpoints.RESOURCES).then();
    }
    @Step("Получить список файлов")
    public ValidatableResponse getFile() {
        return given().spec(Specifications.requestSpec())
                .when().get(Endpoints.FILES).then();
    }
    @Step("Получить последние загруженные")
    public ValidatableResponse getLastUploaded() {
        return given().spec(Specifications.requestSpec())
                .when().get(Endpoints.LAST_UPLOADED).then();
    }
    @Step("Получить ссылку для скачивания: {path}")
    public ValidatableResponse getDownloadLink(String path) {
        return given().spec(Specifications.requestSpec())
                .queryParam("path", path)
                .when().get(Endpoints.DOWNLOAD).then();
    }
    @Step("Получить ссылку для загрузки: {path}")
    public ValidatableResponse getUploadLink(String path) {
        return given().spec(Specifications.requestSpec())
                .queryParam("path", path)
                .when().get(Endpoints.UPLOAD).then();
    }

    @Step("Создать папку: {path}")
    public ValidatableResponse createFolder(String path) {
        return given().spec(Specifications.requestSpec())
                .queryParam("path", path)
                .when().put(Endpoints.RESOURCES).then();
    }
    @Step("Опубликовать: {path}")
    public ValidatableResponse publish(String path) {
        return given().spec(Specifications.requestSpec())
                .queryParam("path", path)
                .when().put(Endpoints.PUBLISH).then();
    }
    @Step("Отменить публикацию: {path}")
    public ValidatableResponse unpublish(String path) {
        return given().spec(Specifications.requestSpec())
                .queryParam("path", path)
                .when().put(Endpoints.UNPUBLISH).then();
    }
    @Step("Копировать: {from} → {to}")
    public ValidatableResponse copy(String from, String to) {
        return given().spec(Specifications.requestSpec())
                .queryParam("from", from).queryParam("path", to)
                .when().post(Endpoints.COPY).then();
    }
    @Step("Переместить: {from} → {to}")
    public ValidatableResponse move(String from, String to) {
        return given().spec(Specifications.requestSpec())
                .queryParam("from", from).queryParam("path", to)
                .when().post(Endpoints.MOVE).then();
    }

    @Step("Обновить метаданные: {path}")
    public ValidatableResponse updateMetadata(String path, ResourcePatch body) {
        return given().spec(Specifications.requestSpec())
                .queryParam("path", path).body(body)
                .when().patch(Endpoints.RESOURCES).then();
    }
    @Step("Удалить: {path} (permanently={permanently})")
    public ValidatableResponse delete(String path, boolean permanently) {
        return given().spec(Specifications.requestSpec())
                .queryParam("path", path).queryParam("permanently", permanently)
                .when().delete(Endpoints.RESOURCES).then();
    }

    @Step("Создать папку без авторизации: {path}")
    public ValidatableResponse createFolderWithInvalidToken(String path) {
        return given()
                .baseUri(Config.baseurl)
                .contentType("application/json")
                .header("Authorization", "OAuth invalid_token")
                .filter(new AllureRestAssured())
                .queryParam("path", path)
                .when().put(Endpoints.RESOURCES).then();
    }
}
