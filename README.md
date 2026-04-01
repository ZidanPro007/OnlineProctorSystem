# Online Proctor System

Online Proctor System is a Java Swing desktop application for conducting a timed MCQ exam with basic proctoring features.

## Features

- Role-based login for Student and Proctor.
- Student flow: Login -> Start Exam -> Attempt 20 MCQs -> Submit.
- 10-minute countdown timer during exam.
- Anti-cheating check: if exam window loses focus, student is marked as `Cheated`.
- Automatic webcam snapshots every 15 seconds during exam.
- Result storage in `results.txt`.
- Proctor dashboard to:
  - View all student results.
  - View captured snapshots from `snapshots/`.
  - Remove a student result.

## Default Credentials

### Student Accounts

- `student1` / `pass123`
- `student2` / `pass234`
- `student3` / `pass345`
- `student4` / `pass456`

### Proctor Account

- `proctor1` / `admin123`

## Project Structure (Key Files)

- `src/onlineproctorsystem/Main.java`: Actual app entry point (opens login window).
- `src/onlineproctorsystem/LoginFrame.java`: Role-based login UI.
- `src/onlineproctorsystem/StudentDashboard.java`: Student start screen.
- `src/onlineproctorsystem/ExamFrame.java`: Exam UI, timer, snapshot trigger, anti-cheating.
- `src/onlineproctorsystem/ProctorDashboard.java`: Results + snapshot monitoring UI.
- `src/onlineproctorsystem/ResultManager.java`: Save/remove result data.
- `src/onlineproctorsystem/WebcamUtility.java`: Webcam capture helper.

## Requirements

- Windows/Linux/macOS
- JDK 23 (project is configured with source/target 23)
- Apache Ant (for command-line Ant build/run)
- Webcam device (for snapshot capture)

## Libraries Used

JAR files are already available in `lib/`:

- `webcam-capture-0.3.12.jar`
- `bridj-0.7.0.jar`
- `slf4j-api-1.7.36.jar`
- `slf4j-simple-1.7.36.jar`

## How To Run

## Option 1: Run in NetBeans (Recommended)

1. Open the project folder in NetBeans.
2. Right-click project -> Properties -> Run.
3. Set Main Class to: `onlineproctorsystem.Main`
4. Build and Run the project.

Note:
`nbproject/project.properties` currently has `main.class=onlineproctorsystem.OnlineProctorSystem`, and that class has an empty `main` method. The functional entry point is `onlineproctorsystem.Main`.

## Option 2: Run from Terminal (Windows PowerShell)

From the project root:

```powershell
ant clean
ant compile
java -cp "build/classes;lib/*" onlineproctorsystem.Main
```

## Option 3: Build Runnable JAR with Ant

If you want to run via `ant run` or as a JAR, first update the main class in `nbproject/project.properties`:

```properties
main.class=onlineproctorsystem.Main
```

Then run:

```powershell
ant clean
ant jar
ant run
```

## Output Files

- `results.txt`: Appended as `username,score,status`
- `snapshots/`: Captured webcam images, named like `student1_snap_1.jpg`

## Notes

- First snapshot is taken after 15 seconds, then every 15 seconds.
- If no webcam is detected, the exam still runs, but snapshot capture will log errors.
- The current exam question set is hardcoded in `ExamFrame.java`.