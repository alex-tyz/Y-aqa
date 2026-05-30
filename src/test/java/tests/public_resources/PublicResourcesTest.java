package tests.public_resources;

import factory.TestDataFactory;
import io.qameta.allure.Feature;
import model.Resource;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import tests.BaseTest;
import tests.Tags;

import static org.assertj.core.api.Assertions.assertThat;

@Feature("Публичные ресурсы")
public class PublicResourcesTest extends BaseTest {

    @Test
    @Tag(Tags.REGRESSION)
    @DisplayName("метаинфо публичного ресурса по public_key")
    void getPublicResource() {
        String path = TestDataFactory.uniqueFolderPath("public_meta");
        registerForCleanup(path);

        resources.createFolder(path).statusCode(201);
        resources.publish(path).statusCode(200);

        String key = resources.getResource(path)
                .statusCode(200)
                .extract().as(Resource.class)
                .getPublicKey();

        Resource publicResource = publicResources.getPublicResource(key)
                .statusCode(200)
                .extract().as(Resource.class);

        assertThat(publicResource.getPublicKey()).isEqualTo(key);
    }

    @Test
    @Tag(Tags.REGRESSION) @Tag(Tags.NEGATIVE)
    @DisplayName("невалидный public_key")
    void getPublicInvalidKey() {
        publicResources.getPublicResource("invalid_key_12345")
                .statusCode(404);
    }
}