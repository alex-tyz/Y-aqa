package tests.resources;

import factory.TestDataFactory;
import io.qameta.allure.Feature;
import model.Linka;
import model.Resource;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import tests.BaseTest;
import tests.Tags;

import static org.assertj.core.api.Assertions.assertThat;

@Feature("Публикация")
public class PublishTest extends BaseTest {

    @Test
    @Tag(Tags.SMOKE)
    @DisplayName("публикация, у ресурса появляется public_url")
    void publish() {
        String path = TestDataFactory.uniqueFolderPath("publish");
        registerForCleanup(path);

        resources.createFolder(path).statusCode(201);

        Linka link = resources.publish(path)
                .statusCode(200)
                .extract().as(Linka.class);
        assertThat(link.getHref()).isNotBlank();

        Resource published = resources.getResource(path)
                .statusCode(200)
                .extract().as(Resource.class);
        assertThat(published.getPublicUrl()).isNotBlank();
    }

    @Test
    @Tag(Tags.REGRESSION)
    @DisplayName("отмена публикации убирает public_url")
    void unpublish() {
        String path = TestDataFactory.uniqueFolderPath("unpublish");
        registerForCleanup(path);

        resources.createFolder(path).statusCode(201);
        resources.publish(path).statusCode(200);
        resources.unpublish(path).statusCode(200);

        Resource resource = resources.getResource(path)
                .statusCode(200)
                .extract().as(Resource.class);
        assertThat(resource.getPublicUrl()).isNull();
    }
}
