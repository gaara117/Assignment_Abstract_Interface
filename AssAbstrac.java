package AssingmentAbstract_interface;

public class AssAbstrac {
}

//********* ABSTRACT CLASS *********
abstract class Course {
    private String courseId;
    private String title;
    private int duration;
    private double baseFee;

    public Course(String courseId, String title, int duration, double baseFee) {
        this.courseId = courseId;
        this.baseFee = baseFee;
        this.title = title;
        this.duration = duration;
    }

    public String getCourseId() { return courseId; }
    public String getTitle() { return title; }
    public int getDuration() { return duration; }
    public double getBaseFee() { return baseFee; }

    public void setTitle(String title) { this.title = title; }

    public void setDuration(int duration) {
        if (duration > 0)
            this.duration = duration;
    }

    public void setBaseFee(double baseFee) {
        if (baseFee > 0)
            this.baseFee = baseFee;
    }

    // Abstract methods
    public abstract double CalculateFee();
    public abstract void enrollStudent(String studentName);

    // Concrete method
    public void displayCourseDetails() {
        System.out.println("Course ID: " + courseId);
        System.out.println("Title: " + title);
        System.out.println("Duration: " + duration);
    }
}

//********* INTERFACES *********
interface Enroll {
    void enrollStudent(String studentName);
}

interface Certifiable {
    void issueCertificate(String studentName);
}

interface Trackable {
    void trackProgress(String studentName, int progressPercent);
}

interface Schedulable {
    void scheduleClass(String date, String time);
}

//********* DISCOUNT *********
interface DiscountStrategy {
    double applyDiscount(double fee);
}

class SeasonalDiscount implements DiscountStrategy {
    @Override
    public double applyDiscount(double fee) {
        return fee * 0.85; // 15% discount
    }
}