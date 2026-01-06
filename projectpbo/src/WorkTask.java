//import java.time.LocalDate;
//
//public class WorkTask extends Task {
//    private String company;
//
//    public WorkTask(String title, String description, String company, LocalDate deadline) {
//        super(title, description, deadline);
//        this.company = company;
//    }
//
//    @Override
//    public String getTaskType() {
//        return "Tugas Pekerjaan - " + company;
//    }
//}
//
import java.time.LocalDate;

public class WorkTask extends Task {
    private String perusahaan;

    public WorkTask(String title, String desc, String pr, LocalDate deadline) {
        super(title, desc, deadline);
        this.perusahaan = pr;
    }

    @Override
    public String toString() {
        return "[Kerja] " + title + " (" + perusahaan + ") | " + deadline + " | " + status;
    }
}

