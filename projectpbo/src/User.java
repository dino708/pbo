//import java.util.ArrayList;
//import java.util.List;
//
//public class User {
//    private String name;
//    private List<Task> taskList;
//
//    public User(String name) {
//        this.name = name;
//        this.taskList = new ArrayList<>();
//    }
//
//    public void addTask(Task task) {
//        taskList.add(task);
//    }
//
//    public List<Task> getTaskList() {
//        return taskList;
//    }
//}

import java.util.ArrayList;
import java.util.List;

public class User {
    private String name;
    private List<Task> taskList = new ArrayList<>();

    public User(String name) {
        this.name = name;
    }

    public void addTask(Task task) {
        taskList.add(task);
    }

    public List<Task> getTaskList() {
        return taskList;
    }
}

