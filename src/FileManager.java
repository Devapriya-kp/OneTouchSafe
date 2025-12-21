import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class FileManager {

    public boolean fileExists(String path) {
        File file = new File(path);
        return file.exists() && file.isFile();
    }

    public String readFile(String path) throws IOException {
        FileReader reader = new FileReader(path);
        StringBuilder content = new StringBuilder();
        int ch;

        while ((ch = reader.read()) != -1) {
            content.append((char) ch);
        }

        reader.close();
        return content.toString();
    }

    public void writeFile(String path, String data) throws IOException {
        FileWriter writer = new FileWriter(path);
        writer.write(data);
        writer.close();
    }
}
