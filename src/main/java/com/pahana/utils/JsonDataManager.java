package com.pahana.utils;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import java.io.*;
import java.lang.reflect.Type;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/**
 * JSON Data Manager using Singleton Pattern for data persistence
 * Design Patterns Used:
 * - Singleton Pattern: Ensures single instance for data consistency
 * - Template Method Pattern: Generic save/load operations
 * - Strategy Pattern: Different JSON serialization strategies
 * - Observer Pattern: File change notifications (future extension)
 */
public class JsonDataManager {
    private static volatile JsonDataManager instance;
    private final Gson gson;
    private final String dataDirectory;
    private final ReadWriteLock lock;
    
    // Thread-safe Singleton implementation
    private JsonDataManager() {
        this.gson = new GsonBuilder()
            .registerTypeAdapter(LocalDateTime.class, new LocalDateTimeAdapter())
            .setPrettyPrinting()
            .create();
        // Use user's home directory for data storage in development
        String userHome = System.getProperty("user.home");
        this.dataDirectory = userHome + "/pahana_edu_data/";
        this.lock = new ReentrantReadWriteLock();
        initializeDataDirectory();
    }
    
    public static JsonDataManager getInstance() {
        if (instance == null) {
            synchronized (JsonDataManager.class) {
                if (instance == null) {
                    instance = new JsonDataManager();
                }
            }
        }
        return instance;
    }
    
    private void initializeDataDirectory() {
        File dir = new File(dataDirectory);
        System.out.println("DEBUG: Data directory: " + dataDirectory);
        if (!dir.exists()) {
            boolean created = dir.mkdirs();
            System.out.println("DEBUG: Data directory created: " + created);
        } else {
            System.out.println("DEBUG: Data directory already exists");
        }
    }
    
    /**
     * Template Method Pattern - Generic save operation
     */
    public <T> boolean saveData(String fileName, List<T> data) {
        lock.writeLock().lock();
        try {
            File file = new File(dataDirectory + fileName);
            File backupFile = new File(dataDirectory + fileName + ".backup");
            
            // Create backup before saving
            if (file.exists()) {
                copyFile(file, backupFile);
            }
            
            try (FileWriter writer = new FileWriter(file)) {
                gson.toJson(data, writer);
                return true;
            }
        } catch (IOException e) {
            System.err.println("Error saving data to " + fileName + ": " + e.getMessage());
            return false;
        } finally {
            lock.writeLock().unlock();
        }
    }
    
    /**
     * Template Method Pattern - Generic load operation
     */
    public <T> List<T> loadData(String fileName, Type listType) {
        lock.readLock().lock();
        try {
            File file = new File(dataDirectory + fileName);
            
            if (!file.exists()) {
                return new ArrayList<>(); // Return mutable empty list if file doesn't exist
            }
            
            try (FileReader reader = new FileReader(file)) {
                List<T> data = gson.fromJson(reader, listType);
                return data != null ? data : new ArrayList<>();
            }
        } catch (IOException e) {
            System.err.println("Error loading data from " + fileName + ": " + e.getMessage());
            return new ArrayList<>();
        } finally {
            lock.readLock().unlock();
        }
    }
    
    /**
     * Save single object
     */
    public <T> boolean saveSingleData(String fileName, T data) {
        lock.writeLock().lock();
        try {
            File file = new File(dataDirectory + fileName);
            
            try (FileWriter writer = new FileWriter(file)) {
                gson.toJson(data, writer);
                return true;
            }
        } catch (IOException e) {
            System.err.println("Error saving single data to " + fileName + ": " + e.getMessage());
            return false;
        } finally {
            lock.writeLock().unlock();
        }
    }
    
    /**
     * Load single object
     */
    public <T> T loadSingleData(String fileName, Class<T> clazz) {
        lock.readLock().lock();
        try {
            File file = new File(dataDirectory + fileName);
            
            if (!file.exists()) {
                return null;
            }
            
            try (FileReader reader = new FileReader(file)) {
                return gson.fromJson(reader, clazz);
            }
        } catch (IOException e) {
            System.err.println("Error loading single data from " + fileName + ": " + e.getMessage());
            return null;
        } finally {
            lock.readLock().unlock();
        }
    }
    
    /**
     * Backup data files
     */
    public boolean backupAllData() {
        lock.writeLock().lock();
        try {
            File dataDir = new File(dataDirectory);
            File backupDir = new File(dataDirectory + "backups/" + System.currentTimeMillis() + "/");
            
            if (!backupDir.mkdirs()) {
                return false;
            }
            
            File[] files = dataDir.listFiles((dir, name) -> name.endsWith(".json"));
            if (files != null) {
                for (File file : files) {
                    copyFile(file, new File(backupDir, file.getName()));
                }
            }
            return true;
        } catch (Exception e) {
            System.err.println("Error backing up data: " + e.getMessage());
            return false;
        } finally {
            lock.writeLock().unlock();
        }
    }
    
    private void copyFile(File source, File destination) throws IOException {
        try (FileInputStream fis = new FileInputStream(source);
             FileOutputStream fos = new FileOutputStream(destination)) {
            
            byte[] buffer = new byte[4096];
            int bytesRead;
            while ((bytesRead = fis.read(buffer)) != -1) {
                fos.write(buffer, 0, bytesRead);
            }
        }
    }
    
    public String getDataDirectory() {
        return dataDirectory;
    }
}