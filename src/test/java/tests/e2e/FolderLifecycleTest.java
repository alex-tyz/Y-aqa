package tests.e2e;

import factory.TestDataFactory;
import io.qameta.allure.*;

import model.Linka;
import model.Resource;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import tests.BaseTest;
import tests.Tags;

import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

@Feature("E2E")
public class FolderLifecycleTest extends BaseTest {

    @Test
    @Tag(Tags.E2E)
    @DisplayName("Жизненный цикл папки")
    @Description("Проверяет все ключевые операции над папкой в правильном порядке")
    void lifecycle() {
        String folder = TestDataFactory.uniqueFolderPath("lifecycle");
        String copy   = TestDataFactory.uniqueFolderPath("lifecycle_copy");
        String moved  = TestDataFactory.uniqueFolderPath("lifecycle_moved");


        Linka created = resources.createFolder(folder)
                .statusCode(201).extract().as(Linka.class);
        assertThat(created.getHref()).isNotBlank();


        Resource folderRes = resources.getResource(folder)
                .statusCode(200).extract().as(Resource.class);
        assertThat(folderRes.getType()).isEqualTo("dir");


        Resource patched = resources.updateMetadata(folder,
                        TestDataFactory.patch(Map.of("tag", "e2e")))
                .statusCode(200).extract().as(Resource.class);
        assertThat(patched.getCustomProperties()).containsEntry("tag", "e2e");


        resources.copy(folder, copy).statusCode(201);
        resources.move(copy, moved).statusCode(201);


        resources.publish(folder).statusCode(200);
        Resource published = resources.getResource(folder)
                .statusCode(200).extract().as(Resource.class);
        assertThat(published.getPublicUrl()).isNotBlank();


        resources.unpublish(folder).statusCode(200);


        resources.delete(moved, false).statusCode(204);
        resources.getResource(moved).statusCode(404);


        Resource trashRoot = trash.getTrash()
                .statusCode(200).extract().as(Resource.class);
        String trashedPath = trashRoot.getEmbedded().getItems().stream()
                .map(Resource::getPath)
                .filter(p -> p != null && p.contains(moved.substring(1)))
                .findFirst()
                .orElseThrow(() -> new AssertionError("Не найдено в корзине: " + moved));
        trash.restore(trashedPath).statusCode(201);


        resources.delete(folder, true).statusCode(204);
        resources.delete(moved, true).statusCode(204);
    }
}