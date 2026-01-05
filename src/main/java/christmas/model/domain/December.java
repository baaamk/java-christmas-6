package christmas.model.domain;

import java.time.LocalDate;
import java.util.List;

public class December {
    private static final Integer PREFIX_YEAR = 2023;
    private static final Integer PREFIX_MONTH = 12;

    private final LocalDate localDate;
    private final boolean star;

    private December(LocalDate localDate,boolean star) {
        this.localDate = localDate;
        this.star = star;
    }

    public static December of(int day) {
        if (isStar(day)) {
            return new December(LocalDate.of(PREFIX_YEAR, PREFIX_MONTH, day), true);
        }
        return new December(LocalDate.of(PREFIX_YEAR, PREFIX_MONTH, day), false);
    }

    public static boolean isStar(int day) {
        List<Integer> starDays = List.of(3, 10, 17, 24, 25, 31);
        return starDays.contains(day);
    }
}
