package com.mobilebanking;

import com.google.inject.Inject;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class TransactionService {
    private final Connection connection;

    @Inject
    public TransactionService(Connection connection) {
        this.connection = connection;
    }

    public void saveTransaction(Transaction transaction) {
        String sql = "INSERT INTO transactions (amount, description, disputed) VALUES (?, ?, ?)";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setDouble(1, transaction.getAmount());
            stmt.setString(2, transaction.getDescription());
            stmt.setInt(3, transaction.isDisputed() ? 1 : 0);
            stmt.executeUpdate();
            System.out.println("Транзакцію збережено в БД: " + transaction.getDescription());
        } catch (SQLException e) {
            throw new RuntimeException("Помилка збереження транзакції", e);
        }
    }
}