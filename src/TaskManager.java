import java.util.List;
import java.util.ArrayList;
import java.util.Optional;

public class TaskManager {
    private List<Task> taskList = null;

    TaskManager() {
        this.taskList = new ArrayList<Task>();
    }
    public void add(Task task) {
        this.taskList.add(task);
    }

    public Optional<Task> getTaskById(int id) {
        Task task = null;

        for (Task taskLoop : this.taskList) {
            if (taskLoop.getId() == id) {
                task = taskLoop;
                break;
            }
        }

        return Optional.ofNullable(task);
    }

    public void outTasks() {
        for (Task taskLoop : this.taskList) {
            taskLoop.sayHello();
        }
    }

    public void outTasks(String status) {
        for (Task taskLoop : this.taskList) {
            if (status.equals(taskLoop.getStatus())) {
                taskLoop.sayHello();
            }
        }
    }

    public void saveTaskToFile(String fileName) {
        StringBuilder sb = new StringBuilder();
        sb.append("[\n");

        for (Task task : this.taskList) {
            sb.append(task.getJSON());
            sb.append(",\n");
        }

        // delete last ,\n
        if (!taskList.isEmpty()) {
            sb.deleteCharAt(sb.length() - 2);
        }

        sb.append("]\n");

        FileManager.loadToFile(fileName, String.valueOf(sb));
    }

    public void loadTaskFromFile(String fileName) {
        String fileData = FileManager.loadFromFile(fileName);

        if (!fileData.isEmpty()) {
            fileData = fileData.replace("[", "").replace("]", "");
            String[] listTasks = fileData.split(",\n");

            for (String taskJsonLoop : listTasks) {
                this.taskList.add(Task.getTaskFromJSON(taskJsonLoop));
            }
        } else {
            System.out.println("File is empty");
        }
    }

    public void deleteTaskById(int id) {
        Optional<Task> taskOptional = this.getTaskById(id);
        if (taskOptional.isEmpty()) {
            System.out.printf("Id %d not found\n", id);
        } else {
            this.taskList.remove(taskOptional.get());
            System.out.printf("Task %d deleted\n", id);
        }
    }

    public void changeTaskDescription(int id, String description) {
        Optional<Task> taskOptional = this.getTaskById(id);
        if (taskOptional.isEmpty()) {
            System.out.printf("Id %d not found\n", id);
        } else {
            Task task = taskOptional.get();
            task.setDescription(description);
            System.out.println("Description updated");
        }
    }

    public void changeTaskStatus(int id, String status) {
        Optional<Task> optionalTask = this.getTaskById(id);
        if (optionalTask.isEmpty()) {
            System.out.printf("Id %d not found\n", id);
            return;
        }

        Task task = optionalTask.get();

        switch (status.toUpperCase()) {
            case "IN-PROGRESS": {
                task.setStatusInProg();
                break;
            }
            case "DONE": {
                task.setStatusDone();
                break;
            }
            case "TODO": {
                task.setStatusToDo();
                break;
            }
            default: {
                System.out.println("Status not found");
            }
        }
    }

    public static void main(String[] args) {
        TaskManager tm = new TaskManager();
        tm.loadTaskFromFile("test.json");
        tm.outTasks();
    }
}
