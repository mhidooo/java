package Club_sportif.model;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.locks.ReentrantLock;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class FileManager<T> {

    private final Path filePath;
    private final ExecutorService executor;
    private final ReentrantLock lock;
    private final CsvMapper<T> mapper;

    // ✅ CONSTRUCTEUR GÉNÉRIQUE
    public FileManager(String fileName, CsvMapper<T> mapper) {
        this.filePath = Paths.get(fileName);
        this.mapper = mapper;
        this.executor = Executors.newFixedThreadPool(4);
        this.lock = new ReentrantLock();
    }

    // 🔹 ÉCRITURE CSV (THREAD SAFE)
    public void writeToFile(List<T> data) {
        executor.submit(() -> {
            lock.lock();
            try {
                if (!Files.exists(filePath)) {
                    Files.createFile(filePath);
                }

                try (BufferedWriter writer = Files.newBufferedWriter(filePath)) {
                    data.forEach(e -> {
                        try {
                            writer.write(mapper.toCsv(e));
                            writer.newLine();
                        } catch (IOException ex) {
                            throw new RuntimeException(ex);
                        }
                    });
                }

            } catch (IOException e) {
                System.err.println("❌ Erreur écriture CSV : " + e.getMessage());
            } finally {
                lock.unlock();
            }
        });
    }

    // 🔹 LECTURE CSV (PARALLÈLE)
    public Future<List<T>> readFromFile() {
        return executor.submit(() -> {
            lock.lock();
            try (Stream<String> lines = Files.lines(filePath)) {

                return lines
                        .filter(line -> !line.isBlank())
                        .map(mapper::fromCsv)
                        .collect(Collectors.toList());

            } catch (IOException e) {
                System.err.println("❌ Erreur lecture CSV : " + e.getMessage());
                return Collections.emptyList();
            } finally {
                lock.unlock();
            }
        });
    }

    // 🔹 FERMETURE PROPRE
    public void shutdown() {
        executor.shutdown();
    }
}
