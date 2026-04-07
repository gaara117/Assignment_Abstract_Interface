package AssingmentAbstract_interface;

public class ELearningSystem {

    public static void main(String[] args) {

        try {
            System.out.println("========= CREATE COURSES =========");

            Course online1 = new OnlineCourse("C1", "Java Programming", 25, 10, "Zoom");
            Course online2 = new OnlineCourse("C2", "Web Development", 15, 8, "Moodle");
            Course offline1 = new OfflineCourse("C3", "Networking", 20, 20, "Mogadishu", 50);

            ((OnlineCourse) online1).setDiscountStrategy(new SeasonalDiscount());

            System.out.println("\n========= CREATE STUDENTS =========");

            Student s1 = new Student("S1", "Ali");
            Student s2 = new Student("S2", "Asha");

            System.out.println("\n========= ENROLL STUDENTS =========");

            s1.enroll(online1);
            s1.enroll(offline1);

            s2.enroll(online2);

            ((OnlineCourse) online1).enrollStudent("Ali");
            ((OfflineCourse) offline1).enrollStudent("Ali");
            ((OnlineCourse) online2).enrollStudent("Asha");

            System.out.println("\n========= CALCULATE FEES =========");

            System.out.println("Online1 Fee: " + online1.CalculateFee());
            System.out.println("Online2 Fee: " + online2.CalculateFee());
            System.out.println("Offline Fee: " + offline1.CalculateFee());

            System.out.println("\n========= TRACK PROGRESS =========");

            ((OnlineCourse) online1).trackProgress("Ali", 80);

            System.out.println("\n========= SCHEDULE CLASS =========");

            ((OfflineCourse) offline1).scheduleClass("10-May", "10:00 AM");

            System.out.println("\n========= ISSUE CERTIFICATE =========");

            ((OfflineCourse) offline1).issueCertificate("Ali");

            System.out.println("\n========= VIEW STUDENT COURSES =========");

            s1.viewCourses();
            s2.viewCourses();

            System.out.println("\n========= COURSE DETAILS =========");

            online1.displayCourseDetails();
            System.out.println("------------------");
            online2.displayCourseDetails();
            System.out.println("------------------");
            offline1.displayCourseDetails();

        } catch (Exception e) {
            System.out.println("Error occurred: " + e.getMessage());
        }
    }
}