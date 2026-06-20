package LessonsPractice;

import java.io.FileReader;
import java.io.IOException;

public class Throws {
    static void readFile(String path) throws IOException {
        new FileReader(path);
    }

    public static void main(String[] args) {
        try {
            readFile("file.txt");
        } catch (IOException e) {
            System.out.println("файл не найден");;
        }
    }
}