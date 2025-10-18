package condition1;

public class Grade {
    public String getGrade(int score) {
       String grade; //Mendeklarasikan variabel grade
       
       //Menentukan grade berdasarkan score menggunakan if-else
       if (score >= 90) {
            return "Grade: A";
        } else if (score >= 80) {
            return "Grade: B";
        } else if (score >= 70) {
            return "Grade: C";
        } else if (score >= 60) {
            return "Grade: D";
        } else {
            return "Grade: F";
        }
    }
}