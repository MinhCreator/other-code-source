package com.components;

import javax.swing.*;

public class MainFrame extends JFrame {
    private int width;
    private int height;
    
    public MainFrame(int width, int height, String title) {
        super(title);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(width, height);
        this.setResizable(true);
        this.setVisible(true);
    }
    
}
