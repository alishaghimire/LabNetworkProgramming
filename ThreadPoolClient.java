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

public class ThreadPoolClient {
    public static void main(String[] args) throws Exception {

        Socket s = new Socket("localhost", 6005);

        BufferedReader in = new BufferedReader(
            new InputStreamReader(s.getInputStream()));

        PrintWriter out = new PrintWriter(
            s.getOutputStream(), true);

        out.println("Hello Server");

        System.out.println(in.readLine());

        s.close();
    }
}

