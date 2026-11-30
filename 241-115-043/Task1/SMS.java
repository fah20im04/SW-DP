package StudentRecords;
public class SMS {
    public void checkLowGPA(Student student){
        if(student.getGpa() < 2.0){
            System.out.println("CGPA ALERT => Yours son is having a relation");
        }
    }
}
