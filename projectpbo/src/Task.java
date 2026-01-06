//import java.time.LocalDate;
//
//public abstract class Task {
//    protected String title;
//    protected String description;
//    protected LocalDate deadline;
//    protected StatusTask status;
//
//    public Task(String title, String description, LocalDate deadline) {
//        this.title = title;
//        this.description = description;
//        this.deadline = deadline;
//        this.status = StatusTask.BELUM_SELESAI;
//    }
//
//    public void markAsCompleted() {
//        this.status = StatusTask.SELESAI;
//    }
//
//    public StatusTask getStatus() {
//        return status;
//    }
//
//    public LocalDate getDeadline() {
//        return deadline;
//    }
//
//    // Polimorfisme
//    public abstract String getTaskType();
//
//    public void display() {
//        System.out.println("Judul      : " + title);
//        System.out.println("Deskripsi  : " + description);
//        System.out.println("Deadline   : " + deadline);
//        System.out.println("Status     : " + status);
//        System.out.println("Jenis      : " + getTaskType());
//    }
//}
import java.time.LocalDate;

public abstract class Task {
    protected String title;
    protected String description;
    protected LocalDate deadline;
    protected StatusTask status;

    public Task(String title, String description, LocalDate deadline) {
        this.title = title;
        this.description = description;
        this.deadline = deadline;
        this.status = StatusTask.BELUM_SELESAI;
    }

    public void markAsCompleted() {
        status = StatusTask.SELESAI;
    }

    public StatusTask getStatus() {
        return status;
    }

    public LocalDate getDeadline() {
        return deadline;
    }
    public void display() {
        System.out.println(this);
    }


    // 🔥 INI YANG MEMBUAT DATA TAMPIL DI JLIST
    @Override
    public String toString() {
        return title + " | " + deadline + " | " + status;
    }
}

