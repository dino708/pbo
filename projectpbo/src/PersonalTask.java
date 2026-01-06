//import java.time.LocalDate;
//
//public class PersonalTask extends Task {
//    public PersonalTask(String title, String description, LocalDate deadline) {
//        super(title, description, deadline);
//    }
//
//    @Override
//    public String getTaskType() {
//        return "Tugas Pribadi";
//    }
//}
//
import java.time.LocalDate;

public class PersonalTask extends Task {

    public PersonalTask(String title, String desc, LocalDate deadline) {
        super(title, desc, deadline);
    }

    @Override
    public String toString() {
        return "[Pribadi] " + title + " | " + deadline + " | " + status;
    }
}

