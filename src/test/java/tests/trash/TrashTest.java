package tests.trash;

import factory.TestDataFactory;
import io.qameta.allure.Feature;
import model.Resource;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import tests.BaseTest;
import tests.Tags;

import static org.assertj.core.api.Assertions.assertThat;

@Feature("Корзина")
public class TrashTest extends BaseTest {

    @Test
    @Tag(Tags.SMOKE)
    @DisplayName("корзина десериализуется в Resource")
    void getTrash() {
        Resource trashRoot = trash.getTrash()
                .statusCode(200)
                .extract().as(Resource.class);

        assertThat(trashRoot.getEmbedded()).isNotNull();
        assertThat(trashRoot.getEmbedded().getItems()).isNotNull();
    }

    @Test
    @Tag(Tags.REGRESSION)
    @DisplayName("восстановление из корзины")
    void restore() {
        String path = TestDataFactory.uniqueFolderPath("trash_restore");
        registerForCleanup(path);

        resources.createFolder(path).statusCode(201);
        resources.delete(path, false).statusCode(204);

        Resource trashRoot = trash.getTrash()
                .statusCode(200)
                .extract().as(Resource.class);

        String trashedPath = trashRoot.getEmbedded().getItems().stream()
                .map(Resource::getPath)
                .filter(p -> p != null && p.contains(path.substring(1)))
                .findFirst()
                .orElseThrow(() -> new AssertionError("Не найдено в корзине: " + path));

        trash.restore(trashedPath).statusCode(201);
    }

    @Test
    @Tag(Tags.REGRESSION)
    @DisplayName("очистка корзины")
    void clear() {
        String path = TestDataFactory.uniqueFolderPath("trash_clear");
        resources.createFolder(path).statusCode(201);
        resources.delete(path, false).statusCode(204);

        int status = trash.clear().extract().statusCode();
        assertThat(status).isIn(202, 204);
    }
}