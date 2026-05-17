package ie.atu.rollcallservice.controller;

import ie.atu.rollcallservice.model.Attendance;
import org.springframework.web.bind.annotation.*;
import ie.atu.rollcallservice.exception.InvalidAttendanceException;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/rollcall")
public class RollCallController {

    private List<Attendance> attendanceList = new ArrayList<>();

    public RollCallController() {
    }

    @PostMapping("/EnterName&ifPresent(y/n)")
    public String addAttendance(@RequestBody Attendance attendance) {
        String answer = attendance.getPresent();

        if (answer == null ||
                (!answer.equalsIgnoreCase("Y") && !answer.equalsIgnoreCase("N"))) {
            throw new InvalidAttendanceException(
                    "Invalid attendance value. Please enter Y/y for yes or N/n for no."
            );
        }

        attendance.setPresent(answer.toUpperCase());
        attendanceList.add(attendance);

        return attendance.getName() + " added to roll call";
    }

    @GetMapping("/PrintList")
    public String printAttendanceList() {
        String result = "Attendance List\n\n";

        for (Attendance attendance : attendanceList) {
            String status;

            if (attendance.getPresent().equalsIgnoreCase("Y")) {
                status = "Present";
            } else {
                status = "Absent";
            }

            result += "Name: " + attendance.getName() + "\n";
            result += "Present: " + status + "\n\n";
        }

        return result;
    }

}