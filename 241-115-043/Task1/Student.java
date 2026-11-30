package StudentRecords;
public class Student {
    private String name;
    private double gpa;
    private String gPhone;
    
    public Student(String name, double gpa, String gPhone){
        this.name = name;
        this.gpa = gpa;
        this.gPhone = gPhone;
    }

    public double getGpa() {
        return gpa;
    }
    public String getgPhone() {
        return gPhone;
    }
    public String getName() {
        return name;
    }

}
