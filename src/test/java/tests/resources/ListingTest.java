package tests.resources;

import io.qameta.allure.Feature;
import model.ResourceList;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import tests.BaseTest;
import tests.Tags;

import static org.assertj.core.api.Assertions.assertThat;

@Feature("Файлы и папки")
public class ListingTest extends BaseTest {

    @Test
    @Tag(Tags.SMOKE)
    @DisplayName("список файлов")
    void getFiles() {
        ResourceList list = resources.getFile()
                .statusCode(200)
                .extract().as(ResourceList.class);

        assertThat(list.getItems()).isNotNull();
    }

    @Test
    @Tag(Tags.REGRESSION)
    @DisplayName("ResourceList")
    void getLastUploaded() {
        ResourceList list = resources.getLastUploaded()
                .statusCode(200)
                .extract().as(ResourceList.class);

        assertThat(list.getItems()).isNotNull();
    }
}
