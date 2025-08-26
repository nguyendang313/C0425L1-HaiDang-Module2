package com.exam.bank.util;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class CsvUtil {
    public static void ensureParentDir(Path file) throws IOException {
        Path parent = file.toAbsolutePath().getParent();
        if (parent != null && !Files.exists(parent)) {
            Files.createDirectories(parent); // tạo thư mục nếu chưa có
        }
        if (!Files.exists(file)) {
            Files.createFile(file); // tạo file rỗng nếu chưa có
        }
    }

    public static List<String> readAllLines(Path file) throws IOException {
        ensureParentDir(file);
        return Files.readAllLines(file, StandardCharsets.UTF_8);
    }

    public static void writeAllLines(Path file, List<String> lines) throws IOException {
        ensureParentDir(file);
        Files.write(file, lines, StandardCharsets.UTF_8);
    }
}
