package condition1;

public class DayOfWeek {
    public String getDayName(int dayNumber) {
        //Variabel untuk menyimpan nama hari
        String dayName;
        //Switch-case untuk menentukan nama hari berdasarkan nomor hari
         switch (dayNumber) {
            case 1:
                dayName = "Monday";
                break;
            case 2:
                dayName = "Tuesday";
                break;
            case 3:
                dayName = "Wednesday";
                break;
            case 4:
                dayName = "Thursday";
                break;
            case 5:
                dayName = "Friday";
                break;
            case 6:
                dayName = "Saturday";
                break;
            case 7:
                dayName = "Sunday";
                break;
            default:
                // Jika input tidak dalam rentang 1–7
                dayName = "Unknown";
                break;
        }

        // Gabungkan dengan format yang diharapkan oleh test case
        return "Day: " + dayName;
    }
}