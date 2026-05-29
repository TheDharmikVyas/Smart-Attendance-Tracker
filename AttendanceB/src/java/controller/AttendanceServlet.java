package controller;

import service.AttendanceCalculatorService;
import service.BunkCalculatorService;
import service.MilestoneCalculatorService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/attendance")
public class AttendanceServlet extends HttpServlet {


private final AttendanceCalculatorService attendanceService =
        new AttendanceCalculatorService();

private final BunkCalculatorService bunkService =
        new BunkCalculatorService();

private final MilestoneCalculatorService milestoneService =
        new MilestoneCalculatorService();

@Override
protected void doPost(HttpServletRequest request,
                      HttpServletResponse response)
        throws ServletException, IOException {

    try {

        int totalLectures =
                Integer.parseInt(
                        request.getParameter("totalLectures"));

        int attendedLectures =
                Integer.parseInt(
                        request.getParameter("attendedLectures"));

        int bunkLectures = 0;

        String bunkInput =
                request.getParameter("bunkLectures");

        if (bunkInput != null &&
                !bunkInput.trim().isEmpty()) {

            bunkLectures =
                    Integer.parseInt(bunkInput);
        }

        if (attendedLectures > totalLectures) {

            request.setAttribute(
                    "error",
                    "Attended lectures cannot exceed total lectures.");

            request.getRequestDispatcher("index.jsp")
                    .forward(request, response);

            return;
        }

        double attendance =
                attendanceService.calculateAttendance(
                        totalLectures,
                        attendedLectures);

        String status =
                attendanceService.getStatus(attendance);

        int safeBunks =
                bunkService.calculateSafeBunks(
                        totalLectures,
                        attendedLectures);

        double attendanceAfterSafeBunks =
                bunkService.attendanceAfterBunk(
                        totalLectures,
                        attendedLectures,
                        safeBunks);

        double attendanceAfterUserBunk =
                bunkService.attendanceAfterBunk(
                        totalLectures,
                        attendedLectures,
                        bunkLectures);

        boolean isSafe =
                attendanceAfterUserBunk >= 75;

        int nextMilestone =
                milestoneService.getNextMilestone(
                        attendance);

        int lecturesNeeded =
                milestoneService.lecturesNeeded(
                        totalLectures,
                        attendedLectures,
                        nextMilestone);

        request.setAttribute(
                "attendance",
                attendance);

        request.setAttribute(
                "status",
                status);

        request.setAttribute(
                "safeBunks",
                safeBunks);

        request.setAttribute(
                "attendanceAfterSafeBunks",
                attendanceAfterSafeBunks);

        request.setAttribute(
                "bunkLectures",
                bunkLectures);

        request.setAttribute(
                "attendanceAfterUserBunk",
                attendanceAfterUserBunk);

        request.setAttribute(
                "isSafe",
                isSafe);

        request.setAttribute(
                "nextMilestone",
                nextMilestone);

        request.setAttribute(
                "lecturesNeeded",
                lecturesNeeded);

        request.getRequestDispatcher("result.jsp")
                .forward(request, response);

    } catch (Exception e) {

        request.setAttribute(
                "error",
                "Invalid input. Please try again.");

        request.getRequestDispatcher("index.jsp")
                .forward(request, response);
    }
}

}
