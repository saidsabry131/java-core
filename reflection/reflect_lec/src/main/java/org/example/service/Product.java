package org.example.service;

import org.example.annotation.Call;

public class Product {

    private Product(){}
    public Product(int y,String z){

    }
    private String name;
    private double price;
    public int quantity;
    @Call(order = 1)
    public void addProduct(){
        System.out.println("Product added");
    }
    public void addProduct(String name){
        System.out.println("Product added : "+name);
    }

    @Call(order = 2)
    public void editProduct(){
        System.out.println("Product edited");
    }



}
