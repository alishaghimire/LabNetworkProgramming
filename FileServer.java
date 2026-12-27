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

public class FileServer {
    public static void main(String[] args) throws Exception {
        ServerSocket ss = new ServerSocket(5004);
        System.out.println("Waiting for file...");

        Socket s = ss.accept();

        InputStream in = s.getInputStream();
        FileOutputStream out =
            new FileOutputStream("D:\\received.txt");

        byte[] data = new byte[1024];
        int n;

        while ((n = in.read(data)) != -1) {
            out.write(data, 0, n);
        }

        out.close();
        s.close();
        ss.close();

        System.out.println("File Received Successfully");
    }
}

