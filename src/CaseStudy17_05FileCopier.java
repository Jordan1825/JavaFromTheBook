import java.io.*;
import java.util.Random;

public class CaseStudy17_05FileCopier {
    public static void main(String[] args) throws IOException {
        if (args.length != 2) {
            System.out.println("Usage: java CopyFile sourceFile targetFile");
            System.exit(1);
        }

        File sourceFile = new File(args[0]);
        File targetFile  = new File(args[1]);

        if (!sourceFile.exists()) {
            createSourceFile(sourceFile);
        }

        if (targetFile.exists()) {
            System.out.println("Target file " + targetFile.getName() + " already exists");
            System.exit(3);
        }

        int totalBytes = copy(sourceFile, targetFile);
        System.out.println(totalBytes + " bytes copied");

        changeFirstCharacter(targetFile, 'J');
        System.out.println("First character of " + targetFile.getName() + " changed to J");
    }

    public static void createSourceFile(File file) throws IOException {
        try (PrintWriter output = new PrintWriter(file)){
            output.println("Hello from Java!");
            output.println("This fle was made by code");
        }
        System.out.println("Created " + file.getName());
    }
    public static int copy(File source, File target) throws IOException {
        int totalBytes = 0;
        byte[] buffer = new byte[1024];

        try (RandomAccessFile input = new RandomAccessFile(source, "r"); RandomAccessFile output = new RandomAccessFile(target, "rw")) {
            int bytesRead;
            while ((bytesRead = input.read(buffer)) != -1) {
                output.write(buffer, 0, bytesRead);
                totalBytes += bytesRead;
            }
        }
        return totalBytes;



    }
    public static void changeFirstCharacter(File file, char newChar) throws IOException {
        try (RandomAccessFile raf = new RandomAccessFile(file, "rw")) {
            raf.seek(0);
            raf.writeByte(newChar);
        }
    }

}
