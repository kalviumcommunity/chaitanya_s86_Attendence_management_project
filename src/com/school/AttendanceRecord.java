package com.school;

public class AttendanceRecord {
    private final Person person;
    private final int courseId;
    private final String status;
    private final String date; // simple date string for display

    public AttendanceRecord(Person person, int courseId, String status) {
        this(person, courseId, status, "") ;
    }

    public AttendanceRecord(Person person, int courseId, String status, String date) {
        this.person = person;
        this.courseId = courseId;
        this.date = date == null ? "" : date;

        if ("Present".equalsIgnoreCase(status) || "Absent".equalsIgnoreCase(status)) {
            this.status = status.substring(0,1).toUpperCase() + status.substring(1).toLowerCase();
        } else {
            this.status = "Invalid";
            System.out.println("Warning: Invalid status entered for person " + person.getName() + ". Setting to 'Invalid'.");
        }
    }

    public Person getPerson() {
        return person;
    }

    public int getCourseId() {
        return courseId;
    }

    public String getStatus() {
        return status;
    }

    public String getDate() {
        return date;
    }

    public void displayRecord() {
        System.out.println(toString());
    }

    @Override
    public String toString() {
        String base = String.format("%s (ID: %d, %s) - Course ID: %d - %s",
                person.getName(), person.getId(), person.getClass().getSimpleName(), courseId, status);
        if (!date.isEmpty()) base += " [" + date + "]";
        return base;
    }
}
