package hei.school;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

public class GradeCalculator {


    public static double calculate(double rawPoints, double maxPoints, LocalDate deadline, LocalDateTime submittedAt) {
        if (maxPoints <= 0) return 0;

        long daysLate = 0;
        if (submittedAt != null && submittedAt.toLocalDate().isAfter(deadline)) {
            daysLate = ChronoUnit.DAYS.between(deadline, submittedAt.toLocalDate());
        }

        double penaltyPercent = Math.min(daysLate, 5) * 0.1;

        double penalizedPoints = rawPoints * (1 - penaltyPercent);

        double gradeOn20 = (penalizedPoints / maxPoints) * 20;

        return Math.round(gradeOn20 * 10) / 10.0;
    }
}
