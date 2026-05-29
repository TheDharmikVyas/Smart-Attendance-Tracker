package service;

public class AttendanceCalculatorService {

    public double calculateAttendance(int totalLectures,
                                      int attendedLectures) {

        if (totalLectures <= 0) {
            return 0;
        }

        double attendance =
                ((double) attendedLectures / totalLectures) * 100;

        return Math.round(attendance * 100.0) / 100.0;
    }

    public String getStatus(double attendance) {

        if (attendance < 75) {
            return "Critical";
        }

        if (attendance < 80) {
            return "Safe";
        }

        if (attendance < 85) {
            return "Good";
        }

        if (attendance < 90) {
            return "Excellent";
        }

        return "Outstanding";
    }
}