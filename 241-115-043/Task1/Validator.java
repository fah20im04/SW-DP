package StudentRecords;
class Validator {
    public boolean isValidGpa(double gpa) {
        if (gpa >= 0.0 && gpa <= 4.0) {
            return true;
        } else {
            return false;
        }
    }
}
