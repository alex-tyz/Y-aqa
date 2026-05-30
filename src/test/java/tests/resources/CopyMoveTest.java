package tests.resources;

import constants.ApiErrors;
import factory.TestDataFactory;
import io.qameta.allure.Feature;
import model.ApiError;
import model.Linka;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import tests.BaseTest;
import tests.Tags;

import static org.assertj.core.api.Assertions.assertThat;

@Feature("Файлы и папки")
public class CopyMoveTest extends BaseTest {

    @Test
    @Tag(Tags.SMOKE)
    @DisplayName("копирование папки")
    void copyFolder() {
        String src = TestDataFactory.uniqueFolderPath("copy_src");
        String dst = TestDataFactory.uniqueFolderPath("copy_dst");
        registerForCleanup(src);
        registerForCleanup(dst);

        resources.createFolder(src).statusCode(201);

        Linka link = resources.copy(src, dst)
                .statusCode(201)
                .extract().as(Linka.class);

        assertThat(link.getHref()).isNotBlank();
    }

    @Test
    @Tag(Tags.REGRESSION) @Tag(Tags.NEGATIVE)
    @DisplayName("несуществующий ресурс")
    void copyNonExistent() {
        ApiError error = resources.copy(
                        TestDataFactory.uniqueFolderPath("ghost"),
                        TestDataFactory.uniqueFolderPath("dst"))
                .statusCode(404)
                .extract().as(ApiError.class);

        assertThat(error.getError()).isEqualTo(ApiErrors.DISK_NOT_FOUND);
    }

    @Test
    @Tag(Tags.SMOKE)
    @DisplayName("перемещение папки,исходная исчезает")
    void moveFolder() {
        String src = TestDataFactory.uniqueFolderPath("move_src");
        String dst = TestDataFactory.uniqueFolderPath("move_dst");
        registerForCleanup(src);
        registerForCleanup(dst);

        resources.createFolder(src).statusCode(201);

        Linka link = resources.move(src, dst)
                .statusCode(201)
                .extract().as(Linka.class);
        assertThat(link.getHref()).isNotBlank();

        resources.getResource(src).statusCode(404);
    }

    @Test
    @Tag(Tags.REGRESSION) @Tag(Tags.NEGATIVE)
    @DisplayName("перемещение в занятый путь")
    void moveConflict() {
        String src = TestDataFactory.uniqueFolderPath("move_c_src");
        String dst = TestDataFactory.uniqueFolderPath("move_c_dst");
        registerForCleanup(src);
        registerForCleanup(dst);

        resources.createFolder(src).statusCode(201);
        resources.createFolder(dst).statusCode(201);
        resources.move(src, dst).statusCode(409);
    }
}