# 📚 Smart Attendance Tracker

A Java-based web application that helps students track their attendance percentage, simulate safe bunks, and plan ahead to reach attendance milestones.

---

## ✨ Features

- **Attendance Calculator** — Instantly compute your current attendance percentage
- **Status Indicator** — Know where you stand: Critical, Safe, Good, Excellent, or Outstanding
- **Bunk Simulator** — Find out how many lectures you can safely miss while staying above 75%
- **Bunk Impact Preview** — See exactly what your attendance will look like after bunking N lectures
- **Milestone Tracker** — Know how many consecutive lectures you need to attend to hit your next target (75% → 80% → 85% → 90% → 95% → 100%)

---

## 🖥️ Tech Stack

| Layer | Technology |
|---|---|
| Language | Java 24 |
| Runtime | Jakarta EE 10 (Servlet + JSP) |
| Server | Apache Tomcat 10+ |
| Frontend | JSP, HTML5, CSS3 |
| Build Tool | Apache Ant (NetBeans project) |
| IDE | Apache NetBeans |

---

## 📁 Project Structure

```
Smart-Attendance-Tracker/
└── AttendanceB/
    ├── src/
    │   └── java/
    │       ├── controller/
    │       │   └── AttendanceServlet.java      # Handles HTTP POST, wires services together
    │       └── service/
    │           ├── AttendanceCalculatorService.java  # Calculates % and status label
    │           ├── BunkCalculatorService.java         # Safe bunk count & post-bunk %
    │           └── MilestoneCalculatorService.java    # Next milestone & lectures needed
    ├── web/
    │   ├── index.jsp       # Input form (total, attended, bunk count)
    │   ├── result.jsp      # Results dashboard
    │   ├── style.css       # Styling
    │   └── WEB-INF/
    │       └── web.xml     # Servlet configuration
    ├── dist/
    │   └── AttendanceB.war # Ready-to-deploy WAR file
    └── build.xml           # Ant build script
```

---

## 🚀 Getting Started

### Prerequisites

- Java Development Kit (JDK) 24+
- Apache Tomcat 10.1+
- Apache Ant (or Apache NetBeans IDE)

### Option 1 — Deploy the WAR directly (quickest)

1. Download or build `AttendanceB.war` from the `dist/` folder.
2. Copy it into Tomcat's `webapps/` directory.
3. Start Tomcat:
   ```bash
   $CATALINA_HOME/bin/startup.sh   # Linux/macOS
   $CATALINA_HOME\bin\startup.bat  # Windows
   ```
4. Open your browser and go to:
   ```
   http://localhost:8080/AttendanceB/
   ```

### Option 2 — Build from source with Ant

```bash
git clone https://github.com/TheDharmikVyas/Smart-Attendance-Tracker.git
cd Smart-Attendance-Tracker/AttendanceB

# Build the WAR
ant build

# Deploy (make sure CATALINA_HOME is set)
ant deploy
```

### Option 3 — Open in NetBeans

1. Launch Apache NetBeans.
2. **File → Open Project** and select the `AttendanceB` folder.
3. Right-click the project → **Run** (NetBeans will build and deploy to a configured Tomcat instance automatically).

---

## 🧮 How It Works

### Attendance Calculation

```
Attendance (%) = (Attended Lectures / Total Lectures) × 100
```

### Status Thresholds

| Attendance | Status |
|---|---|
| < 75% | 🔴 Critical |
| 75% – 79.99% | 🟡 Safe |
| 80% – 84.99% | 🟢 Good |
| 85% – 89.99% | 💙 Excellent |
| ≥ 90% | ⭐ Outstanding |

### Safe Bunk Calculator

The app incrementally simulates skipping lectures until attendance would drop below **75%**, then reports the last safe count.

### Milestone Tracker

Milestones: **75% → 80% → 85% → 90% → 95% → 100%**

For each milestone, it calculates the minimum number of consecutive lectures you must attend (and not miss) to cross the threshold.

---

## 📸 Pages

| Page | Description |
|---|---|
| `index.jsp` | Enter total lectures, attended lectures, and optional bunk count |
| `result.jsp` | View your attendance %, bunk simulation result, and next milestone |

---

## 🤝 Contributing

Contributions are welcome!

1. Fork the repository
2. Create a feature branch: `git checkout -b feature/your-feature`
3. Commit your changes: `git commit -m "Add your feature"`
4. Push to your branch: `git push origin feature/your-feature`
5. Open a Pull Request

---

## 👤 Author

**Dharmik Vyas**
- GitHub: [@TheDharmikVyas](https://github.com/TheDharmikVyas)

---

