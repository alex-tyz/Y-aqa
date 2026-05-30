package tests.resources;

import constants.ApiErrors;
import factory.TestDataFactory;
import io.qameta.allure.Feature;
import model.ApiError;
import model.Linka;
import model.Resource;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import tests.BaseTest;
import tests.Tags;

import static org.assertj.core.api.Assertions.assertThat;

@Feature("Файлы и папки")
public class FolderCrudTest extends BaseTest {

    @Test
    @Tag(Tags.SMOKE)
    @DisplayName("создать папку")
    void createFolder() {
        String path = TestDataFactory.uniqueFolderPath("crud");
        registerForCleanup(path);

        Linka link = resources.createFolder(path)
                .statusCode(201)
                .extract().as(Linka.class);

        assertThat(link.getHref()).contains("disk");
        assertThat(link.getMethod()).isEqualTo("GET");
    }

    @Test
    @Tag(Tags.REGRESSION) @Tag(Tags.NEGATIVE)
    @DisplayName("создание существующей папки")
    void createFolderConflict() {
        String path = TestDataFactory.uniqueFolderPath("crud_conflict");
        registerForCleanup(path);

        resources.createFolder(path).statusCode(201);

        ApiError error = resources.createFolder(path)
                .statusCode(409)
                .extract().as(ApiError.class);

        assertThat(error.getError()).isEqualTo(ApiErrors.PATH_POINTS_TO_EXISTENT_DIR);
    }

    @Test
    @Tag(Tags.SMOKE)
    @DisplayName("корневая папка")
    void getRoot() {
        Resource root = resources.getResource("/")
                .statusCode(200)
                .extract().as(Resource.class);

        assertThat(root.getType()).isEqualTo("dir");
        assertThat(root.getName()).isEqualTo("disk");
    }

    @Test
    @Tag(Tags.REGRESSION) @Tag(Tags.NEGATIVE)
    @DisplayName("несуществующий путь")
    void getNonExistent() {
        ApiError error = resources.getResource(TestDataFactory.uniqueFolderPath("ghost"))
                .statusCode(404)
                .extract().as(ApiError.class);

        assertThat(error.getError()).isEqualTo(ApiErrors.DISK_NOT_FOUND);
    }

    @Test
    @Tag(Tags.SMOKE)
    @DisplayName("удаление папки")
    void deleteFolder() {
        String path = TestDataFactory.uniqueFolderPath("crud_del");

        resources.createFolder(path).statusCode(201);
        resources.delete(path, true).statusCode(204);
    }

    @Test
    @Tag(Tags.REGRESSION) @Tag(Tags.NEGATIVE)
    @DisplayName("удаление несуществующей")
    void deleteNonExistent() {
        ApiError error = resources.delete(TestDataFactory.uniqueFolderPath("ghost"), true)
                .statusCode(404)
                .extract().as(ApiError.class);

        assertThat(error.getError()).isEqualTo(ApiErrors.DISK_NOT_FOUND);
    }
}
