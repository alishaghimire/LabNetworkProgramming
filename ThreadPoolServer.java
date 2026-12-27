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
import java.util.concurrent.*;

public class ThreadPoolServer {

    public static void main(String[] args) throws Exception {

        ServerSocket ss = new ServerSocket(6005);

        ExecutorService pool =
            Executors.newFixedThreadPool(5);

        System.out.println("Server Started");

        while (true) {
            Socket s = ss.accept();

            pool.execute(() -> {
                try {
                    BufferedReader in = new BufferedReader(
                        new InputStreamReader(s.getInputStream()));

                    PrintWriter out = new PrintWriter(
                        s.getOutputStream(), true);

                    String msg = in.readLine();

                    System.out.println("Request: " + msg);

                    out.println("Server Response: " + msg);

                    s.close();

                } catch (Exception e) {
                    System.out.println(e);
                }
            });
        }
    }
}
