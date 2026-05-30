package tests.resources;

import factory.TestDataFactory;
import io.qameta.allure.Feature;
import model.Resource;
import model.ResourcePatch;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import tests.BaseTest;
import tests.Tags;

import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

@Feature("Файлы и папки")
public class MetadataTest extends BaseTest {

    @Test
    @Tag(Tags.REGRESSION)
    @DisplayName("custom_properties сохраняются (запрос и ответ через DTO)")
    void updateMetadata() {
        String path = TestDataFactory.uniqueFolderPath("meta");
        registerForCleanup(path);

        resources.createFolder(path).statusCode(201);

        ResourcePatch patch = TestDataFactory.patch(Map.of("tag", "autotest", "env", "qa"));

        Resource updated = resources.updateMetadata(path, patch)
                .statusCode(200)
                .extract().as(Resource.class);

        assertThat(updated.getCustomProperties())
                .containsEntry("tag", "autotest")
                .containsEntry("env", "qa");
    }
}