package models;

public class Student {
    private int studentID;
    private String firstName;
    private String lastName;
    private int firstColloquium;
    private int secondColloquium;
    private int freelanceWork;
    private int attendanceScore;

    public int getStudentID() {
        return studentID;
    }

    public void setStudentID(int studentID) {
        this.studentID = studentID;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public int getFirstColloquium() {
        return firstColloquium;
    }

    public void setFirstColloquium(int firstColloquium) {
        this.firstColloquium = firstColloquium;
    }

    public int getSecondColloquium() {
        return secondColloquium;
    }

    public void setSecondColloquium(int secondColloquium) {
        this.secondColloquium = secondColloquium;
    }

    public int getFreelanceWork() {
        return freelanceWork;
    }

    public void setFreelanceWork(int freelanceWork) {
        this.freelanceWork = freelanceWork;
    }

    public int getAttendanceScore() {
        return attendanceScore;
    }

    public void setAttendanceScore(int attendanceScore) {
        this.attendanceScore = attendanceScore;
    }

    public int getTotalScore() {
        return firstColloquium + secondColloquium + freelanceWork + attendanceScore;
    }

    public Student(int studentID, String firstName, String lastName, int firstColloquium, int secondColloquium, int freelanceWork, int attendanceScore) {
        this.studentID = studentID;
        this.firstName = firstName;
        this.lastName = lastName;
        this.firstColloquium = firstColloquium;
        this.secondColloquium = secondColloquium;
        this.freelanceWork = freelanceWork;
        this.attendanceScore = attendanceScore;
    }

    @Override
    public String toString() {
        return "ID: " + studentID + "\nFirstName: " + firstName + "\nLastName: " + lastName + "\nFirst Colloquium: " + firstColloquium + "\nSecond Colloquium: " + secondColloquium + "\nFreelance Work: " + freelanceWork + "\nAttendance Score: " + attendanceScore + "\nTotal: " + getTotalScore() + "\n======================================";
    }
}
