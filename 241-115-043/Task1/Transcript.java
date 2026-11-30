package StudentRecords;
class Transcript {
    public void printTranscript(Student student) {
        System.out.println("\nTRANSCRIPT ==========");
        System.out.println("Student Name: " + student.getName());
        System.out.printf("Current GPA:  %.2f\n", student.getGpa());
       
    }
}
