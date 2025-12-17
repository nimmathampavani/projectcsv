package main;

import service.CsvValidator;

public class App {
    public static void main(String[] args) {
        try {
            CsvValidator.validate("sample-data/raw.csv", "sample-data/schema.json");
            System.out.println("Successfully validated & normalized the given raw csv file!");
            System.out.println("Check output/clean.csv, output/rejects.csv, output/stats.csv for the results.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}