/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package onlineproctorsystem;

public class Question {
    String text;
    String[] choices;
    int correctIndex;

    public Question(String text, String[] choices, int correctIndex) {
        this.text = text;
        this.choices = choices;
        this.correctIndex = correctIndex;
    }
}
