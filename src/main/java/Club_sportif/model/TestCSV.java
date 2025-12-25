package Club_sportif.model;

import java.time.LocalDateTime;
import java.util.List;
import java.util.concurrent.Future;

public class TestCSV {
    public static void main(String[] args) throws Exception {

        FileManager<Seance> manager =
                new FileManager<>("seances.csv", new SeanceCsvMapper());

        // Création de séances de test
        List<Seance> seances = List.of(
                new Seance(1, TypeSeance.MUSCULATION,
                        LocalDateTime.of(2025, 1, 10, 18, 0),
                        60,
                        20,
                        1
                ),
                new Seance(2, TypeSeance.YOGA,
                        LocalDateTime.of(2025, 1, 11, 9, 30),
                        45,
                        15,
                        2
                )
        );

        // Écriture parallèle
        manager.writeToFile(seances);

        // Lecture parallèle
        Future<List<Seance>> futureList = manager.readFromFile();

        List<Seance> loaded = futureList.get();
        loaded.forEach(System.out::println);

        manager.shutdown();
    }
}


