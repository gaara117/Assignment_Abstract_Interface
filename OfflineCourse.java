package AssingmentAbstract_interface;

import java.util.ArrayList;

public class OfflineCourse extends Course implements Enroll, Certifiable, Schedulable {

    private String location;
    private double materialFee;
    private ArrayList<String> students = new ArrayList<>();

    public OfflineCourse(String id, String title, int duration, double baseFee,
                         String location, double materialFee) {
        super(id, title, duration, baseFee);
        this.location = location;
        this.materialFee = materialFee;
    }

    @Override
    public double CalculateFee() {
        return getBaseFee() * getDuration() + materialFee + 200;
    }

    @Override
    public void enrollStudent(String name) {
        students.add(name);
        System.out.println(name + " enrolled in Offline Course");
    }

    @Override
    public void issueCertificate(String studentName) {
        System.out.println("Certificate issued to " + studentName);
    }

    @Override
    public void scheduleClass(String date, String time) {
        System.out.println("Class scheduled on " + date + " at " + time);
    }
}