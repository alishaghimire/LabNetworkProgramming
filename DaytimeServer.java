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
import java.time.*;

public class DaytimeServer {
    public static void main(String[] args) throws Exception {
        ServerSocket ss = new ServerSocket(5001);
        System.out.println("Daytime Server Started");

        Socket s = ss.accept();

        PrintWriter out = new PrintWriter(
            s.getOutputStream(), true);

        out.println(LocalDateTime.now());

        s.close();
        ss.close();
    }
}

