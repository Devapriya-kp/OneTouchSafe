package file;

import util.AppException;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class FolderScanner {
    private List<File> scannedFiles;

    public FolderScanner() {
        this.scannedFiles = new ArrayList<>();
    }

    public List<File> scanFolder(File folder) throws AppException {
        scannedFiles.clear();
        
        if (!folder.exists()) {
            throw new AppException("Folder does not exist: " + folder.getPath());
        }
        
        if (!folder.isDirectory()) {
            throw new AppException("Not a folder: " + folder.getPath());
        }
        
        scanRecursive(folder);
        return new ArrayList<>(scannedFiles);
    }

    private void scanRecursive(File folder) {
        File[] files = folder.listFiles();
        if (files == null) return;

        for (File file : files) {
            if (file.isFile()) {
                scannedFiles.add(file);
            } else if (file.isDirectory()) {
                scanRecursive(file);
            }
        }
    }

    public int getFileCount() {
        return scannedFiles.size();
    }

    public List<File> getScannedFiles() {
        return new ArrayList<>(scannedFiles);
    }

    public long getTotalSize() {
        long total = 0;
        for (File file : scannedFiles) {
            total += file.length();
        }
        return total;
    }
}