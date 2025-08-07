import java.util.Optional;


public class Main {

    public static void main(String[] args) {

        if (args.length < 1) {
            System.out.println("Use: java <command> \"<params>\"");
        }
        else {
            TaskManager taskManager = new TaskManager();
            taskManager.loadTaskFromFile("test.json");
            String command = args[0];

            switch (command) {
                case "add": {
                    String description = args[1];
                    taskManager.add(new Task(description));
                    taskManager.outTasks();
                    break;
                }
                case "mark-in-progress": {
                    if (args.length < 2) {
                        System.out.println("params not found");
                    } else {
                        int id = Integer.parseInt(args[1]);
                        taskManager.changeTaskStatus(id, "in-progress");
                    }
                    break;
                }
                case "mark-done": {
                    if (args.length < 2) {
                        System.out.println("params not found");
                    } else {
                        int id = Integer.parseInt(args[1]);
                        taskManager.changeTaskStatus(id, "done");
                    }
                    break;
                }
                case "mark-todo": {
                    if (args.length < 2) {
                        System.out.println("params not found");
                    } else {
                        int id = Integer.parseInt(args[1]);
                        taskManager.changeTaskStatus(id, "todo");
                    }
                    break;
                }
                case "list": {
                    if (args.length > 1) {
                        String status = args[1].toUpperCase();
                        taskManager.outTasks(status);
                    } else {
                        taskManager.outTasks();
                    }
                    break;
                }
                case "update": {
                    if (args.length < 3) {
                        System.out.println("params not found");
                    } else {
                        int id = Integer.parseInt(args[1]);
                        String description = args[2];
                        taskManager.changeTaskDescription(id, description);
                    }
                    break;
                }
                case "delete": {
                    if (args.length < 2) {
                        System.out.println("params not found");
                    } else {
                        int id = Integer.parseInt(args[1]);
                        taskManager.deleteTaskById(id);
                    }
                    break;
                }
                default:
                    System.out.println("Unknown command");
                    break;
            }
            taskManager.saveTaskToFile("test.json");
        }
    }
}