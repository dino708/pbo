//import java.time.LocalDate;
//import java.util.List;
//
//public class TaskFilterService {
//
//    public static void filterByStatus(List<Task> tasks, StatusTask status) {
//        tasks.stream()
//                .filter(t -> t.getStatus() == status)
//                .forEach(Task::display);
//    }
//
//    public static void filterByDeadline(List<Task> tasks, LocalDate beforeDate) {
//        tasks.stream()
//                .filter(t -> t.getDeadline().isBefore(beforeDate))
//                .forEach(Task::display);
//    }
//}
//
import java.time.LocalDate;
import java.util.List;

public class TaskFilterService {

    public static void filterByStatus(List<Task> tasks, StatusTask status) {
        tasks.stream()
                .filter(t -> t.getStatus() == status)
                .forEach(System.out::println);
    }

    public static void filterByDeadline(List<Task> tasks, LocalDate beforeDate) {
        tasks.stream()
                .filter(t -> t.getDeadline().isBefore(beforeDate))
                .forEach(System.out::println);
    }
}

