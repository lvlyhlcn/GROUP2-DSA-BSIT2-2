package javaPackage;


import java.util.LinkedList;

public class Restaurant {
    private int id;
    private String name;
    private String location;
    private LinkedList<MenuItem> menuItems = new LinkedList<MenuItem>();

    public Restaurant(int id, String name, String location){
        this.id = id;
        this.name = name;
        this.location = location;
    }

    public void addMenuItem(MenuItem item){ menuItems.add(item); }

    public int getId(){ return id; }
    public String getName(){ return name; }
    public String getLocation(){ return location; }
    public LinkedList<MenuItem> getMenuItems(){ return menuItems; }
}
