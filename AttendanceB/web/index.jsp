<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE html>

<html>
<head>
    <meta charset="UTF-8">
    <title>Smart Attendance Tracker</title>


<link rel="stylesheet" href="style.css">

<meta name="viewport"
      content="width=device-width, initial-scale=1.0">


</head>

<body>

<div class="container">


<div class="hero-section">

    <h1>📚 Smart Attendance Tracker</h1>

    <p>
        Calculate Attendance, Safe Bunks
        and Future Goals
    </p>

</div>

<div class="card">

    <%
        String error =
                (String) request.getAttribute("error");

        if(error != null){
    %>

    <div class="error-box">
        <%= error %>
    </div>

    <%
        }
    %>

    <form action="attendance" method="post">

        <div class="input-group">

            <label>Total Lectures</label>

            <input type="number"
                   name="totalLectures"
                   min="1"
                   required
                   placeholder="Enter total lectures">

        </div>

        <div class="input-group">

            <label>Attended Lectures</label>

            <input type="number"
                   name="attendedLectures"
                   min="0"
                   required
                   placeholder="Enter attended lectures">

        </div>

        <div class="input-group">

            <label>
                Enter Bunk No.
            </label>

            <input type="number"
                   name="bunkLectures"
                   min="0"
                   value="0"
                   placeholder="Example: 5">

        </div>

        <button type="submit"
                class="btn">

            Calculate Attendance

        </button>

    </form>

</div>

<div class="features">

    <div class="feature-card">

        <h3>📊 Attendance %</h3>

        <p>
            Know your exact attendance.
        </p>

    </div>

    <div class="feature-card">

        <h3>😎 Safe Bunks</h3>

        <p>
            Check how many lectures
            you can safely miss.
        </p>

    </div>

    <div class="feature-card">

        <h3>🎯 Milestones</h3>

        <p>
            Track attendance goals.
        </p>

    </div>

</div>
```

</div>

</body>
</html>
