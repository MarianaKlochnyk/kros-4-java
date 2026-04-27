package service;

import model.Payment;
import java.util.*;

public class PaymentService {

    // Фільтр за адресою
    public List<Payment> filterByAddress(List<Payment> payments, String address) {
        List<Payment> result = new ArrayList<>();
        for (Payment p : payments) {
            if (p.getAddress().equalsIgnoreCase(address)) {
                result.add(p);
            }
        }
        return result;
    }

    // Підсумки по користувачу + послузі
    public Map<String, Double> calculateTotals(List<Payment> payments) {
        Map<String, Double> totals = new HashMap<>();
        for (Payment p : payments) {
            String key = p.getSurname() + " | " + p.getService();
            totals.put(key, totals.getOrDefault(key, 0.0) + p.getAmount());
        }
        return totals;
    }
}