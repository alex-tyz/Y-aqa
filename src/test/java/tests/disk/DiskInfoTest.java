package tests.disk;

import io.qameta.allure.Feature;
import model.DiskResponse;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import tests.BaseTest;
import tests.Tags;

import static org.assertj.core.api.Assertions.assertThat;

@Feature("Информация о диске")
public class DiskInfoTest extends BaseTest {

    @Test
    @Tag(Tags.SMOKE)
    @DisplayName("десериализация в DiskResponse")
    void getDiskInfo() {
        DiskResponse disk = diskClient.getDiskInfo()
                .statusCode(200)
                .extract().as(DiskResponse.class);

        assertThat(disk.getTotalSpace()).isPositive();
        assertThat(disk.getUsedSpace()).isNotNegative();
        assertThat(disk.getSystemFolders()).containsKeys("applications", "downloads");
        assertThat(disk.getUser().getLogin()).isNotBlank();
    }
}