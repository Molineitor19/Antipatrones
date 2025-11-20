/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;

import model.User;
import java.util.*;
import java.nio.file.*;
import java.io.*;

public class UserService {

    private final Path dbPath = Paths.get("users.csv");

    public List<User> loadUsers() {
        List<User> users = new ArrayList<>();
        if (!Files.exists(dbPath)) return users;

        try (BufferedReader br = Files.newBufferedReader(dbPath)) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] p = line.split(";");
                users.add(new User(
                        p.length > 0 ? p[0] : "",
                        p.length > 1 ? p[1] : "",
                        p.length > 2 ? p[2] : ""
                ));
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return users;
    }
}
