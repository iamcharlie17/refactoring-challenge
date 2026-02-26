package edu.iutcs.cr.repository;

import java.io.*;
import java.util.HashSet;
import java.util.Set;

public class FileRepository<T> implements Repository<T> {
    private final String fileName;
    private Set<T> data;

    public FileRepository(String fileName) {
        this.fileName = fileName;
        this.data = loadFromFile();
    }

    @Override
    public Set<T> findAll() {
        return data; // Return current loaded data
    }

    @Override
    public void saveAll(Set<T> items) {
        this.data = items;
        saveToFile();
    }

    @Override
    public void add(T item) {
        data.add(item);
        saveToFile();
    }

    @Override
    public void remove(T item) {
        data.remove(item);
        saveToFile();
    }

    @SuppressWarnings("unchecked")
    private Set<T> loadFromFile() {
        try (ObjectInputStream inputStream = new ObjectInputStream(new FileInputStream(fileName))) {
            return (Set<T>) inputStream.readObject();
        } catch (IOException | ClassNotFoundException e) {
            return new HashSet<>(); // Return empty set if file doesn't exist or is invalid
        }
    }

    private void saveToFile() {
        try (ObjectOutputStream outputStream = new ObjectOutputStream(new FileOutputStream(fileName))) {
            outputStream.writeObject(data);
        } catch (IOException e) {
            System.err.println("Error saving data to " + fileName + ": " + e.getMessage());
        }
    }
}
