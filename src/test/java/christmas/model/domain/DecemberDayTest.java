package christmas.model.domain;

import christmas.exception.ErrorMessage;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.*;

class DecemberDayTest {
    @Test
    @DisplayName("날짜가 정상 입력 된다.")
    void 날짜가_정상_입력_된다() {
        DecemberDay decemberDay = DecemberDay.of(1);
        LocalDate localDate = decemberDay.toLocalDate();
        Assertions.assertThat(localDate).isEqualTo(LocalDate.of(2023, 12, 1));
    }

    @Test
    @DisplayName("날짜에 스타가 있다.")
    void 날짜에_스타가_있다() {
        DecemberDay decemberDay = DecemberDay.of(25);
        Assertions.assertThat(decemberDay.hasStar()).isTrue();
    }

    @Test
    @DisplayName("잘못된 날짜가 입력됐다.")
    void 잘못된_날짜가_입력됐다() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> DecemberDay.of(32))
                        .isInstanceOf(IllegalArgumentException.class)
                        .hasMessage(ErrorMessage.INVALID_DAY_RANGE.getMessage())
        );
    }
}