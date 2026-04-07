package AssingmentAbstract_interface;

import java.util.ArrayList;

public class OnlineCourse extends Course implements Enroll, Trackable {

    private String platform;
    private ArrayList<String> students = new ArrayList<>();
    private DiscountStrategy discountStrategy;

    public OnlineCourse(String id, String title, int duration, double baseFee, String platform) {
        super(id, title, duration, baseFee);
        this.platform = platform;
    }

    public void setDiscountStrategy(DiscountStrategy discountStrategy) {
        this.discountStrategy = discountStrategy;
    }

    @Override
    public double CalculateFee() {
        double fee = getBaseFee() * getDuration() * 0.8;

        if (getDuration() > 20) {
            fee *= 0.9;
        }

        if (discountStrategy != null) {
            fee = discountStrategy.applyDiscount(fee);
        }

        return fee;
    }

    @Override
    public void enrollStudent(String name) {
        students.add(name);
        System.out.println(name + " enrolled in Online Course");
    }

    // Method Overloading
    public void enrollStudent(String name, String email) {
        students.add(name);
        System.out.println(name + " (" + email + ") enrolled in Online Course");
    }

    @Override
    public void trackProgress(String studentName, int progressPercentage) {
        System.out.println(studentName + " progress: " + progressPercentage + "%");
    }
}