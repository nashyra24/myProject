package identifier;

public class StudentInfo {
    // Method untuk menampilkan informasi mahasiswa
    public String showStudentInfo(String name, int age, double gpa) {

        // StringBuilder digunakan agar efisien dalam membangun string
        StringBuilder output = new StringBuilder();

        // Menambahkan setiap baris sesuai format yang diharapkan test case
        output.append("Name: ").append(name).append("\n");
        output.append("Age : ").append(age).append("\n");
        output.append("GPA : ").append(gpa).append("\n");

        // Mengembalikan hasil dalam bentuk string
        return output.toString();
    }
}
