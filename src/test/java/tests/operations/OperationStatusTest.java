package tests.operations;

import constants.ApiErrors;
import io.qameta.allure.Feature;
import model.ApiError;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;

import org.junit.jupiter.api.Test;
import tests.BaseTest;
import tests.Tags;

import static org.assertj.core.api.Assertions.assertThat;

@Feature("Асинхронные операции")
public class OperationStatusTest extends BaseTest {

    @Test
    @Tag(Tags.REGRESSION)
    @Tag(Tags.NEGATIVE)
    @DisplayName("несуществующая операция ")
    void getInvalidOperation() {
        ApiError error = operations.getOperationStatus("ghost_op_id")
                .statusCode(404)
                .extract().as(ApiError.class);

        assertThat(error.getError()).isEqualTo(ApiErrors.OPERATION_NOT_FOUND);
    }
}
