package tests.auth;

import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import tests.BaseTest;
import constants.ApiErrors;
import model.ApiError;
import tests.Tags;
import static org.assertj.core.api.Assertions.assertThat;


@Feature("Авторизация")
public class AuthorizationTest extends BaseTest {

    @Test
    @Tag(Tags.SMOKE)
    @Tag(Tags.NEGATIVE)
    @DisplayName("Запрос с невалидным токеном ")
    void invalidToken() {
        ApiError error = resources.createFolderWithInvalidToken("/unauthorized")
                .statusCode(401)
                .extract().as(ApiError.class);

        assertThat(error.getError()).isEqualTo(ApiErrors.UNAUTHORIZED);
    }
}
