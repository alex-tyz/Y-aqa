package tests.resources;

import constants.ApiErrors;
import factory.TestDataFactory;
import io.qameta.allure.Feature;
import model.ApiError;
import model.UploadLink;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import tests.BaseTest;
import tests.Tags;

import static org.assertj.core.api.Assertions.assertThat;

@Feature("Файлы и папки")
public class UploadDownloadTest extends BaseTest {

    @Test
    @Tag(Tags.SMOKE)
    @DisplayName("ссылка для загрузки ")
    void getUploadLink() {
        String path = TestDataFactory.uniqueFolderPath("upload") + ".txt";
        registerForCleanup(path);

        UploadLink link = resources.getUploadLink(path)
                .statusCode(200)
                .extract().as(UploadLink.class);

        assertThat(link.getHref()).isNotBlank();
        assertThat(link.getMethod()).isEqualTo("PUT");
        assertThat(link.getOperationId()).isNotBlank();
    }

    @Test
    @Tag(Tags.REGRESSION) @Tag(Tags.NEGATIVE)
    @DisplayName("несуществующий файл")
    void getDownloadNonExistent() {
        ApiError error = resources.getDownloadLink(TestDataFactory.uniqueFolderPath("ghost") + ".txt")
                .statusCode(404)
                .extract().as(ApiError.class);

        assertThat(error.getError()).isEqualTo(ApiErrors.DISK_NOT_FOUND);
    }
}