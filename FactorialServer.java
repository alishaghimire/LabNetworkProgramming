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

public class FactorialServer {
    public static void main(String[] args) throws Exception {
        ServerSocket ss = new ServerSocket(5003);
        Socket s = ss.accept();

        BufferedReader in = new BufferedReader(
            new InputStreamReader(s.getInputStream()));

        PrintWriter out = new PrintWriter(
            s.getOutputStream(), true);

        int n = Integer.parseInt(in.readLine());
        long fact = 1;

        for (int i = 1; i <= n; i++) {
            fact *= i;
        }

        out.println("Factorial = " + fact);

        s.close();
        ss.close();
    }
}

