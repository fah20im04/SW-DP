package StudentRecords;
/**
 * Main
 */
public class Main {
    public static void main(String[] args) {
        Validator validator = new Validator();
        Transcript printer = new Transcript();
        SMS sms = new SMS();

        Student[] students = {
            new Student("Dipendra", 3.8, "018 1555-0192"),
            new Student("Sadat Ahmed", 1.5, "019 2555-0143"),
            new Student("Ponjur", -1.5, "017 5555-0058")

        };

        for (Student student : students) {
            if (!validator.isValidGpa(student.getGpa())) {
                System.out.println("Error: Invalid GPA for " + student.getName() + ".\n Skipping.");
                continue;
            }

            printer.printTranscript(student);

            sms.checkLowGPA(student);
        }


    }
}