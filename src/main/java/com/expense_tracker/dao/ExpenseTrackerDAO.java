package com.expense_tracker.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.expense_tracker.models.expenseModel;
import com.expense_tracker.util.DatabaseConnection;

public class ExpenseTrackerDAO {
    private static final String SELECT_ALL_EXPENSES = "SELECT * FROM expense";
    private static final String INSERT_EXPENSE = "INSERT INTO expense(amount, description, category) VALUES (?, ?, ?)";
    private static final String DELETE_EXPENSE = "DELETE FROM expense WHERE id = ?";
    private static final String SELECT_ALL_CATEGORIES = "SELECT * FROM categories";
    private static final String INSERT_CATEGORY = "INSERT INTO categories (name) VALUES (?)";
    private static final String DELETE_CATEGORY = "DELETE FROM categories WHERE id = ?";
    public static int addExpense(String amountText, String description, String category) throws SQLException{
        int rowsAffected = 0;
        try(Connection cn = DatabaseConnection.getDBConnection();
            PreparedStatement ps = cn.prepareStatement(INSERT_EXPENSE);){
                ps.setString(1, amountText);
                ps.setString(2, description);
                ps.setString(3, category);
                rowsAffected = ps.executeUpdate();
        }
        return rowsAffected;
    }
    public static List<expenseModel> getAllExpenses() throws SQLException{
        List<expenseModel> expenses = new ArrayList<>();
        try(Connection cn = DatabaseConnection.getDBConnection();
            PreparedStatement ps = cn.prepareStatement(SELECT_ALL_EXPENSES);
            ResultSet rs = ps.executeQuery();){
                while(rs.next()){
                    expenseModel expense = new expenseModel();
                    expense.setId(rs.getInt("id"));
                    expense.setAmount(rs.getInt("amount"));
                    expense.setDescription(rs.getString("description"));
                    expense.setCategory(rs.getString("category"));
                    expenses.add(expense);
                }
        }
        return expenses;
    }
    public static int deleteExpense(int id) throws SQLException{
        int rowsAffected = 0;
        try(Connection cn = DatabaseConnection.getDBConnection();
            PreparedStatement ps = cn.prepareStatement(DELETE_EXPENSE);){
                ps.setInt(1, id);
                rowsAffected = ps.executeUpdate();
        }
        return rowsAffected;
    }
}
