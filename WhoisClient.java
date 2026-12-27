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

public class WhoisClient {
    public static void main(String[] args) throws Exception {

        Socket s = new Socket("whois.verisign-grs.com", 43);

        PrintWriter out = new PrintWriter(
            s.getOutputStream(), true);

        BufferedReader in = new BufferedReader(
            new InputStreamReader(s.getInputStream()));

        out.println("google.com");

        String line;
        while ((line = in.readLine()) != null) {
            System.out.println(line);
        }

        s.close();
    }
}

