package service;

public class MilestoneCalculatorService {

    public int getNextMilestone(double attendance) {

        if (attendance < 75) {
            return 75;
        }

        if (attendance < 80) {
            return 80;
        }

        if (attendance < 85) {
            return 85;
        }

        if (attendance < 90) {
            return 90;
        }

        if (attendance < 95) {
            return 95;
        }

        return 100;
    }

    public int lecturesNeeded(int totalLectures,
                              int attendedLectures,
                              int targetPercentage) {

        int lectures = 0;

        while (true) {

            int newTotal = totalLectures + lectures;
            int newAttended = attendedLectures + lectures;

            double attendance =
                    ((double) newAttended / newTotal) * 100;

            if (attendance >= targetPercentage) {
                return lectures;
            }

            lectures++;
        }
    }
}