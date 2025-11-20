/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

public class User {
    private final String id;
    private final String name;
    private final String tier;

    public User(String id, String name, String tier) {
        this.id = id;
        this.name = name;
        this.tier = tier;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getTier() { return tier; }

    @Override
    public String toString() {
        return "[" + id + "] " + name + " - tier=" + tier;
    }
}
