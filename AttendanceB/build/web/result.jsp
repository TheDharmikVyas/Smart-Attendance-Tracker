<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE html>

<html>
<head>
    <meta charset="UTF-8">
    <title>Attendance Result</title>


<link rel="stylesheet" href="style.css">

<meta name="viewport"
      content="width=device-width, initial-scale=1.0">


</head>

<body>

<div class="container">

<div class="hero-section">

    <h1>📊 Attendance Analysis</h1>

    <p>Your attendance report is ready</p>

</div>

<div class="results-grid">

    <div class="result-card">

        <h3>Current Attendance</h3>

        <div class="big-number">
            ${attendance}%
        </div>

    </div>


        

    <div class="result-card">

        <h3>Bunk Simulator</h3>

        <p>
            Bunk Lectures:
            <strong>${bunkLectures}</strong>
        </p>

        <p>
            Attendance After Bunking:
            <strong>${attendanceAfterUserBunk}%</strong>
        </p>

        <%
            Boolean safe =
                    (Boolean) request.getAttribute("isSafe");

            if (safe != null && safe) {
        %>

        <div class="safe-box">
            ✅ Safe (Above 75%)
        </div>

        <%
            } else {
        %>

        <div class="unsafe-box">
            ❌ Unsafe (Below 75%)
        </div>

        <%
            }
        %>

    </div>

    <div class="result-card">

        <h3>Next Milestone</h3>

        <div class="big-number">
            ${nextMilestone}%
        </div>

        <p>
            Need
            <strong>${lecturesNeeded}</strong>
            attended lectures
        </p>

    </div>

</div>

<div class="action-section">

    <a href="index.jsp"
       class="btn">

        ← Calculate Again

    </a>

</div>

</div>

</body>
</html>
