/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package onlineproctorsystem;

import java.util.Map;

public class UserManager {
    private static final Map<String, String> studentAccounts = Map.of(
        "student1", "pass123",
        "student2", "pass234",
        "student3", "pass345",
        "student4", "pass456"
    );

    private static final Map<String, String> proctorAccounts = Map.of(
        "proctor1", "admin123"
    );

    public static boolean isValidStudent(String user, String pass) {
        return studentAccounts.containsKey(user) && studentAccounts.get(user).equals(pass);
    }

    public static boolean isValidProctor(String user, String pass) {
        return proctorAccounts.containsKey(user) && proctorAccounts.get(user).equals(pass);
    }
}
