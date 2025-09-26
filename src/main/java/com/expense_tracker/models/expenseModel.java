package com.expense_tracker.models;

public class expenseModel {
    private int id;
    private int amount;
    private String description;
    private String category;

    

    public int getId(){
        return this.id;
    }
    public void setId(int id){

        this.id = id;
    }
    public int getAmount(){
        return this.amount;
    }
    public void setAmount(int amount){
        this.amount = amount;
    }
    public String getDescription(){
        return this.description;
    }
    public void setDescription(String description){
        this.description = description;
    }
    public String getCategory(){
        return this.category;
    }
    public void setCategory(String category){
        this.category = category;
    }
}
