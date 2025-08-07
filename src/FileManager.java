import java.io.File;
import java.io.FileWriter;
import java.io.FileReader;
import java.io.IOException;

public class FileManager {
    final static String DATA_PATH = LocalVar.DATA_PATH;

    public static void createFile(String fileName) {
        File dir = new File(DATA_PATH, "data");

        if (!dir.exists()) {
            dir.mkdir();
        }

        File file = new File(DATA_PATH + "\\data");

        if (!file.exists()) {
            try {
                boolean created = file.createNewFile();
                if (created) {
                    System.out.printf("File %s created\n", fileName);
                }
            } catch (IOException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    public static void loadToFile(String fileName, String text) {
        FileManager.createFile(fileName);

        try {
            FileWriter fileWriter = new FileWriter(DATA_PATH + "\\data\\" + fileName, false);
            fileWriter.write(text);
            fileWriter.flush();
            System.out.println("Tasks were wrote");
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }

    public static String loadFromFile(String fileName) {
        StringBuilder sb = new StringBuilder();
        try {
            FileReader fileReader = new FileReader(DATA_PATH + "\\data\\" + fileName);
            int cymbol;
            while ((cymbol = fileReader.read()) != -1) {
                sb.append(Character.toChars(cymbol));
                //System.out.print(Character.toChars(cymbol));
            }
            System.out.printf("The file \"%s\" has been read\n", fileName);
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }

        return String.valueOf(sb);
    }

}
