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

public class PrimeServer {
    public static void main(String[] args) {
        try {
            ServerSocket ss = new ServerSocket(5000);
            System.out.println("Server Started...");

            while (true) {
                Socket s = ss.accept();
                new Thread(() -> {
                    try {
                        BufferedReader in = new BufferedReader(
                            new InputStreamReader(s.getInputStream()));

                        PrintWriter out = new PrintWriter(
                            s.getOutputStream(), true);

                        int n = Integer.parseInt(in.readLine());
                        boolean prime = n > 1;

                        for (int i = 2; i <= Math.sqrt(n); i++) {
                            if (n % i == 0) {
                                prime = false;
                                break;
                            }
                        }

                        out.println(prime ? "Prime Number" :
                                             "Not Prime Number");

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