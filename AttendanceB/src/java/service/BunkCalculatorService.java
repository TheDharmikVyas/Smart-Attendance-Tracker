package service;

public class BunkCalculatorService {

    public int calculateSafeBunks(int totalLectures,
                                  int attendedLectures) {

        int bunks = 0;

        while (((double) attendedLectures /
                (totalLectures + bunks)) * 100 >= 75) {

            bunks++;
        }

        return bunks - 1;
    }

    public double attendanceAfterBunk(int totalLectures,
                                      int attendedLectures,
                                      int bunks) {

        int newTotal = totalLectures + bunks;

        double attendance =
                ((double) attendedLectures / newTotal) * 100;

        return Math.round(attendance * 100.0) / 100.0;
    }
}