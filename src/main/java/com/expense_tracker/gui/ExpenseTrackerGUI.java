package com.expense_tracker.gui;
import  java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.sql.SQLException;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

import com.expense_tracker.dao.ExpenseTrackerDAO;
import com.expense_tracker.models.expenseModel;

public class ExpenseTrackerGUI extends JFrame {
    private JTable expenseTable;
    private DefaultTableModel tableModel;
    private JTextField amountField;
    private JTextArea descriptionField;
    private JComboBox<String> categoryComboBox;
    private JButton addButton;
    private JButton removeButton;

    public ExpenseTrackerGUI(){
        table();
        setupLayout();
        setupListeners();
        loadTable();

    }
    private void setupListeners(){
        addButton.addActionListener((e)->{
            addExpense();
        });
        expenseTable.getSelectionModel().addListSelectionListener(e->{
            getSelectedRow();
        });
        removeButton.addActionListener(e->{
            removeExpense();
        });
    }
    private void getSelectedRow(){
        int row = expenseTable.getSelectedRow();
        if (row>=0){
            amountField.setText(tableModel.getValueAt(row,1).toString());
        }
    }
    private void loadTable(){
        try {
            List<expenseModel> expenses = ExpenseTrackerDAO.getAllExpenses();
            tableModel.setRowCount(0);
            for(expenseModel expense : expenses){
                Object[] row = {expense.getId(), expense.getAmount(), expense.getDescription(), expense.getCategory()};
                tableModel.addRow(row);
            
                } 
        }
            catch (Exception e) {
            e.printStackTrace();
        }
    }
    private void addExpense(){
        String amountText = amountField.getText().trim();
        String description = descriptionField.getText().trim();
        String category = (String) categoryComboBox.getSelectedItem();
        try{
        int rowAffected = ExpenseTrackerDAO.addExpense(amountText, description, category);
        }
        catch(SQLException e){
            e.printStackTrace();
        }

        categoryComboBox.setSelectedIndex(0);   
        loadTable();
    }
    private void removeExpense(){
        int selectRow = expenseTable.getSelectedRow();
        if(selectRow >=0){
            int id = (int) expenseTable.getValueAt(selectRow, 0);
            int rowsAffected = 0;
            try {
                rowsAffected = ExpenseTrackerDAO.deleteExpense(id);
                if (rowsAffected > 0) {
                    JOptionPane.showMessageDialog(this,"Expense deleted successfully.","Success", JOptionPane.INFORMATION_MESSAGE);
                    loadTable();
                }
                else {
                    JOptionPane.showMessageDialog(this,"Failed to delete expense.","Error", JOptionPane.ERROR_MESSAGE);
                }
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(this,"Error: " + e.getMessage(),"Error", JOptionPane.ERROR_MESSAGE);
            }

        }
    }

    public void table(){
        setTitle("Expense Table");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1200, 1000);
        setLocationRelativeTo(null);
        String[] columnNames = {"ID", "Amount", "Description", "Category"};
        tableModel = new DefaultTableModel(columnNames, 0);
        descriptionField = new JTextArea(5, 20);
        amountField = new JTextField(20);
        String[] categories = {"Food", "Transport", "Utilities", "Entertainment"};
        categoryComboBox = new JComboBox<>(categories);
        addButton = new JButton("Add Expense");
        removeButton = new JButton("Remove Expense");
        expenseTable = new JTable(tableModel);
    }

    private void setupLayout(){
        setLayout(new BorderLayout());

        JPanel inputPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();

        gbc.insets = new Insets(5,5,5,5);

        gbc.gridx = 0;
        gbc.gridy = 0;  
        gbc.fill = GridBagConstraints.NONE;
        inputPanel.add(new JLabel("Amount:"), gbc);

        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        inputPanel.add(amountField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.fill = GridBagConstraints.NONE;
        inputPanel.add(new JLabel("Description:"), gbc);

        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.BOTH;
        gbc.gridwidth = 1;
        JScrollPane descScroll = new JScrollPane(descriptionField);
        inputPanel.add(descScroll, gbc);

        // Row 2: Category label + combobox
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.fill = GridBagConstraints.NONE;
        inputPanel.add(new JLabel("Category:"), gbc);

        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        inputPanel.add(categoryComboBox, gbc);


        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.add(addButton);
        buttonPanel.add(removeButton);

        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.fill = GridBagConstraints.NONE;
        inputPanel.add(buttonPanel, gbc);

        add(new JScrollPane(expenseTable), BorderLayout.CENTER);
        add(inputPanel, BorderLayout.NORTH);
    }
}
