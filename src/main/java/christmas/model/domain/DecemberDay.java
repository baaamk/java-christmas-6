package christmas.model.domain;

import java.time.DayOfWeek;
import java.time.LocalDate;

public class DecemberDay {

    private final int day;

    private DecemberDay(int day) {
        this.day = day;
    }

    public static DecemberDay of(int day){
        validateDay(day);
        return new DecemberDay(day);
    }

    private static void validateDay(int day) {
        if (day < 1 || day > 31) {
            throw new IllegalArgumentException("[ERROR] 유효하지 않은 날짜입니다. 다시 입력해 주세요.");
        }
    }

    public boolean hasStar() {
        return isSunday() || day == 25;
    }

    private boolean isSunday() {
        return toLocalDate().getDayOfWeek() == DayOfWeek.SUNDAY;
    }

    public LocalDate toLocalDate() {
        return LocalDate.of(2023, 12, day);
    }




}

