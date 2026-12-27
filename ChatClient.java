/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.alishakhatricp7;

/**
 *
 * @author Lenovo
 */



import java.net.*;
import java.io.*;
import javax.swing.*;

public class ChatClient extends JFrame {

    JTextArea chat = new JTextArea(15, 30);
    JTextField msg = new JTextField(20);
    JButton send = new JButton("Send");

    PrintWriter out;

    public ChatClient() {
        setTitle("TCP Chat Client");
        setSize(400, 350);
        setLayout(new java.awt.FlowLayout());

        chat.setEditable(false);
        add(new JScrollPane(chat));
        add(msg);
        add(send);

        send.addActionListener(e -> {
            out.println(msg.getText());
            msg.setText("");
        });

        try {
            Socket s = new Socket("localhost", 5000);

            BufferedReader in = new BufferedReader(
                new InputStreamReader(s.getInputStream()));

            out = new PrintWriter(s.getOutputStream(), true);

            new Thread(() -> {
                try {
                    String text;
                    while ((text = in.readLine()) != null) {
                        chat.append(text + "\n");
                    }
                } catch (Exception e) {
                    chat.append("Disconnected\n");
                }
            }).start();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Connection Failed");
        }

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    public static void main(String[] args) {
        new ChatClient();
    }
}