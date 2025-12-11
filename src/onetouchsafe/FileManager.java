package onetouchsafe;

import java.io.File;

public class FileManager {

    public boolean folderExists(String path) {
        File f = new File(path);
        return f.exists() && f.isDirectory();
    }
}
