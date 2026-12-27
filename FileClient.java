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

public class FileClient {
    public static void main(String[] args) throws Exception {
        Socket s = new Socket("localhost", 5004);

        FileInputStream in =
            new FileInputStream("D:\\test.txt");

        OutputStream out = s.getOutputStream();

        byte[] data = new byte[1024];
        int n;

        while ((n = in.read(data)) != -1) {
            out.write(data, 0, n);
        }

        out.flush();
        s.shutdownOutput();

        in.close();
        s.close();

        System.out.println("File Sent Successfully");
    }
}
