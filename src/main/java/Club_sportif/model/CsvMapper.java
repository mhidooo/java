package Club_sportif.model;

public interface CsvMapper<T> {
    String toCsv(T obj);
    T fromCsv(String csvLine);
}

