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
import java.util.*;

public class ChatServer {
    static ArrayList<PrintWriter> clients = new ArrayList<>();

    public static void main(String[] args) {
        try {
            ServerSocket ss = new ServerSocket(5000);
            System.out.println("Chat Server Started...");

            while (true) {
                Socket s = ss.accept();
                System.out.println("Client Connected");

                new Thread(() -> {
                    try {
                        BufferedReader in = new BufferedReader(
                            new InputStreamReader(s.getInputStream()));

                        PrintWriter out = new PrintWriter(
                            s.getOutputStream(), true);

                        synchronized (clients) {
                            clients.add(out);
                        }

                        String msg;
                        while ((msg = in.readLine()) != null) {
                            System.out.println(msg);

                            synchronized (clients) {
                                for (PrintWriter p : clients) {
                                    p.println(msg);
                                }
                            }
                        }

                        synchronized (clients) {
                            clients.remove(out);
                        }
                        s.close();

                    } catch (Exception e) {
                        System.out.println(e);
                    }
                }).start();
            }
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}