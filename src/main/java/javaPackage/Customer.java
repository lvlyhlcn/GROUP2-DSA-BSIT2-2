package javaPackage;

import java.util.LinkedList;

public class Customer {
    private int id;
    private String name;
    private String address;
    private LinkedList<Order> orderHistory = new LinkedList<Order>();

    public Customer(int id, String name, String address){
        this.id = id;
        this.name = name;
        this.address = address;
    }

    public int getId(){ return id; }
    public String getName(){ return name; }
    public String getAddress(){ return address; }
    public LinkedList<Order> getOrderHistory(){ return orderHistory; }

    public void setName(String name){ this.name = name; }
    public void setAddress(String address){ this.address = address; }
    public void setOrderHistory(LinkedList<Order> orderHistory){ this.orderHistory = orderHistory; }
}