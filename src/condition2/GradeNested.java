package condition2;

public class GradeNested {
    public String getGradeInfo(String subject, int score) {
        String grade;
        String subjectInfo;

        // Mengecek nama mata pelajaran terlebih dahulu
        if (subject.equalsIgnoreCase("Math")) {
            subjectInfo = "Math";

            // Kondisi bersarang untuk menentukan grade berdasarkan skor
            if (score >= 90) {
                grade = "A";
            } else if (score >= 75) {
                grade = "B";
            } else if (score >= 60) {
                grade = "C";
            } else {
                grade = "F";
            }

        } else if (subject.equalsIgnoreCase("English")) {
            subjectInfo = "English";

            // Kondisi bersarang untuk menentukan grade English
            if (score >= 85) {
                grade = "A";
            } else if (score >= 70) {
                grade = "B";
            } else if (score >= 60) {
                grade = "C";
            } else {
                grade = "F";
            }

        } else {
            // Jika mapel tidak dikenal
            subjectInfo = "Unknown";
            grade = "N/A";
        }

        // Mengembalikan hasil dalam format yang diharapkan test case
        return "Subject: " + subjectInfo + ", Grade: " + grade;
    }
}