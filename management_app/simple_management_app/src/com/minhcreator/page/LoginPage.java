package com.minhcreator.page;
import javax.swing.*;
import com.formdev.flatlaf.*;
import com.minhcreator.components.*;
import com.minhcreator.utilities.global;

import java.awt.*;
import java.awt.event.*;
import java.util.Dictionary;


public class LoginPage extends JFrame {
    private Dictionary<String, String> loginConfig;
    private mainFrame mainFrame;

    public LoginPage() throws Exception {
        this.loginConfig = global.Config("configuration", "loginPage.properties");
        this.mainFrame = new mainFrame(this.loginConfig);

        init();
    }
    
    public void init() {
        setLocationRelativeTo(this);
        FlatLaf.registerCustomDefaultsSource("resources.theme");
        UIManager.put("defaultFont", new Font("Arial", Font.PLAIN, 14));
        
        FlatDarkLaf.setup();
    }
    
    public static void main(String[] args) {
        
    }

   
}

