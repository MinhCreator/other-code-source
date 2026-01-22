package com.minhcreator.components;

import javax.swing.*;
import java.util.*;

public class mainFrame extends JFrame {
    
    public mainFrame(Dictionary<String, String> args){

        super(args.get("title"));
        this.setSize(Integer.parseInt(args.get("width")), Integer.parseInt(args.get("height")));
        this.setLocation(Integer.parseInt(args.get("location_x")), Integer.parseInt(args.get("location_y")));
        this.setResizable(Boolean.parseBoolean(args.get("windowsResizable")));

        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setVisible(Boolean.parseBoolean(args.get("win_visible")));

    }
    
}