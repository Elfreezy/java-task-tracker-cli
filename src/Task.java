import java.util.Arrays;
import java.util.Date;
import java.text.SimpleDateFormat;

public class Task {
    private static int nextId = 0;
    private int id = 0;
    private String description = null;
    private String status = null;
    private String createdAt = null;
    private String updatedAt = null;
    final static String FORMAT_STRING_DATE = "yyyy-MM-dd_HH:mm:ss";

    Task(String description) {
        this.id = ++Task.nextId;
        this.description = description;
        this.status = "TODO";
        SimpleDateFormat dateFormat = new SimpleDateFormat(FORMAT_STRING_DATE);
        this.createdAt = dateFormat.format(new Date());
    }

    public int getId() {
        return this.id;
    }

    public String getDescription() {
        return this.description;
    }

    public String getStatus() {
        return this.status;
    }

    public String getCreateAt() {
        return this.createdAt;
    }

    public String getUpdateAt() {
        return this.updatedAt;
    }

    public void setId(int newId) {
        this.id = newId;
    }

    public void setId(String newId) {
        this.id = Integer.parseInt(newId);
    }

    // Можно добавить проверку на статусную схему
    public void setStatus(String newStatus) {
        this.status = newStatus.toUpperCase();
    }

    // Можно добавить проверку на формат
    public void setCreatedAt(String newCreatedAt) {
        this.createdAt = newCreatedAt;
    }

    // Можно добавить проверку на формат
    public void setUpdatedAt(String newUpdatedAt) {
        this.updatedAt = newUpdatedAt;
    }

    private void setUpdatedAt() {
        SimpleDateFormat dateFormat = new SimpleDateFormat(FORMAT_STRING_DATE);
        this.updatedAt = dateFormat.format(new Date());
    }

    public void setDescription(String newDescription) {
        this.description = newDescription;
        this.setUpdatedAt();
    }

    public void setStatusToDo() {
        this.status = "todo".toUpperCase();
        this.setUpdatedAt();
        System.out.println("Task:" + String.valueOf(this.id) + " status updated \"" + this.status + "\"");
    }

    public void setStatusInProg() {
        this.status = "in-progress".toUpperCase();
        this.setUpdatedAt();
        System.out.println("Task:" + String.valueOf(this.id) + " status updated \"" + this.status + "\"");
    }

    public void setStatusDone() {
        this.status = "done".toUpperCase();
        this.setUpdatedAt();
        System.out.println("Task:" + String.valueOf(this.id) + " status updated \"" + this.status + "\"");
    }

    // Можно добавить валидацию данных
    public String getJSON() {
        StringBuilder sb = new StringBuilder();

        sb.append("{");
        sb.append("\"id\":" + "\"" + String.valueOf(this.id) + "\",");
        sb.append("\"description\":" + "\"" + this.description + "\",");
        sb.append("\"status\":" + "\"" + this.status + "\",");
        sb.append("\"createdAt\":" + "\"" + this.createdAt + "\",");
        sb.append("\"updatedAt\":" + "\"" + this.updatedAt + "\"");
        sb.append("}");
        return String.valueOf(sb);
    }

    public static Task getTaskFromJSON(String textJSON) {
        textJSON = textJSON.replace("{", "").replace("}", "").replace("\"", "");
        String[] listParams = textJSON.split(",");

        int id = Integer.parseInt(listParams[0].split(":")[1].strip());

        String description = listParams[1].split(":")[1].strip();
        String status = listParams[2].split(":")[1].strip();

        String[] listCreatedAt = listParams[3].split(":");
        listCreatedAt = Arrays.copyOfRange(listCreatedAt, 1, listCreatedAt.length);
        String createdAt = String.join(":", listCreatedAt).strip();

        String[] listUpdatedAt = listParams[4].split(":");
        listUpdatedAt = Arrays.copyOfRange(listUpdatedAt, 1, listUpdatedAt.length);
        String updatedAt = String.join(":", listUpdatedAt).strip();

        Task task = new Task(description);
        task.setId(id);
        task.setStatus(status);
        task.setCreatedAt(createdAt);
        task.setUpdatedAt(updatedAt);

        if (id > nextId) {
            nextId = id;
        }

        return task;
    }

    public void sayHello() {
        System.out.printf("Id %d \t|\t description: %s \t|\t status: %s \t|\t createAt: %s \t|\t updateAt: %s\n",
                this.getId(),
                this.getDescription(),
                this.getStatus(),
                this.getCreateAt(),
                this.getUpdateAt()
        );
    }
}
