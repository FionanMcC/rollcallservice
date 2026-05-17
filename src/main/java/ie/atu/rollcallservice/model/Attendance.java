package ie.atu.rollcallservice.model;

public class Attendance {
    private String name;
    private String present;

    public Attendance() {
    }

    public Attendance(String name, String present) {
        this.name = name;
        this.present = present;
    }

    public String getName() {
        return name;
    }

    public String getPresent() {
        return present;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPresent(String present) {
        this.present = present;
    }
}