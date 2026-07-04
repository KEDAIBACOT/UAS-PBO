package com.mycompany.warmindo;

public class WarmindoApp {

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> {
            new com.mycompany.warmindo.frame.LoginFrame().setVisible(true);
        });
    }
}