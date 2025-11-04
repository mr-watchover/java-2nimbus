<!DOCTYPE html>
<html>
<head>
    <title>Student Attendance Form</title>
    <style>
        body { font-family: Arial; background: #f0f4f8; text-align: center; }
        form { background: white; display: inline-block; padding: 20px; border-radius: 10px; box-shadow: 0 0 10px #ccc; }
        input, select { margin: 10px; padding: 8px; width: 200px; }
        input[type="submit"] { background: #007bff; color: white; border: none; cursor: pointer; }
        input[type="submit"]:hover { background: #0056b3; }
    </style>
</head>
<body>
    <h2>Student Attendance Portal</h2>
    <form action="AttendanceServlet" method="post">
        <label>Student ID:</label><br>
        <input type="text" name="student_id" required><br>

        <label>Date:</label><br>
        <input type="date" name="date" required><br>

        <label>Status:</label><br>
        <select name="status">
            <option value="Present">Present</option>
            <option value="Absent">Absent</option>
        </select><br>

        <input type="submit" value="Submit Attendance">
    </form>
</body>
</html>
