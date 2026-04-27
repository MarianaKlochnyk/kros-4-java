package repository;

import model.Payment;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileManager {
    private String fileName;
    private List<Payment> payments;

    public FileManager(String fileName) {
        this.fileName = fileName;
        this.payments = new ArrayList<>();

        if ((new File(fileName)).exists()) {
            reloadData();
        }
    }

    public List<Payment> getAll() {
        reloadData();
        return payments;
    }

    public void save(List<Payment> payments) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(fileName))) {
            oos.writeObject(payments);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private void reloadData() {
        if ((new File(fileName)).exists()) {
            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(fileName))) {
                payments = (List<Payment>) ois.readObject();
            } catch (IOException | ClassNotFoundException e) {
                throw new RuntimeException(e);
            }
        }
    }
}