/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.alishakhatricp6;

/**
 *
 * @author Lenovo
 */

import java.net.*;
import java.io.*;
import javax.swing.*;

public class SwingClient extends JFrame {

    JTextField txt = new JTextField(15);
    JButton btn = new JButton("Send");
    JLabel result = new JLabel("Enter Message");

    public SwingClient() {
        setTitle("TCP Client");
        setSize(350, 150);
        setLayout(new java.awt.FlowLayout());

        add(txt);
        add(btn);
        add(result);

        btn.addActionListener(e -> {
            try {
                Socket s = new Socket("localhost", 5000);

                BufferedReader in = new BufferedReader(
                    new InputStreamReader(s.getInputStream()));

                PrintWriter out = new PrintWriter(
                    s.getOutputStream(), true);

                out.println(txt.getText());
                result.setText(in.readLine());

                s.close();

          } catch (Exception ex) {
    result.setText("Connection Failed");
    System.out.println(ex);
}
        });

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    public static void main(String[] args) {
        new SwingClient();
    }
}

