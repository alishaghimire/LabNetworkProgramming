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

public class MessageServer {
    public static void main(String[] args) throws Exception {
        ServerSocket ss = new ServerSocket(5002);
        System.out.println("Server Started");

        Socket s = ss.accept();

        BufferedReader in = new BufferedReader(
            new InputStreamReader(s.getInputStream()));

        PrintWriter out = new PrintWriter(
            s.getOutputStream(), true);

        String msg = in.readLine();
        System.out.println("Client: " + msg);

        out.println("Message received successfully");

        s.close();
        ss.close();
    }
}

