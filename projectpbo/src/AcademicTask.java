//import java.time.LocalDate;
//
//public class AcademicTask extends Task {
//    private String subject;
//
//    public AcademicTask(String title, String description, String subject, LocalDate deadline) {
//        super(title, description, deadline);
//        this.subject = subject;
//    }
//
//    @Override
//    public String getTaskType() {
//        return "Tugas Perkuliahan - " + subject;
//    }
//}
//
import java.time.LocalDate;

public class AcademicTask extends Task {
    private String mataKuliah;

    public AcademicTask(String title, String desc, String mk, LocalDate deadline) {
        super(title, desc, deadline);
        this.mataKuliah = mk;
    }

    @Override
    public String toString() {
        return "[Kuliah] " + title + " (" + mataKuliah + ") | " + deadline + " | " + status;
    }
}

