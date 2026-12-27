/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.alishakhatricp5;

/**
 *
 * @author Lenovo
 */

import java.net.*;
import java.io.*;

public class DownloadPage {
    public static void main(String[] args) throws Exception {
        URL url = new URL("https://example.com");
        URLConnection con = url.openConnection();

        InputStream in = con.getInputStream();
        FileOutputStream out =
            new FileOutputStream("D:\\webpage.html");

        byte[] data = new byte[1024];
        int n;

        while ((n = in.read(data)) != -1) {
            out.write(data, 0, n);
        }

        in.close();
        out.close();

        System.out.println("Web page downloaded successfully.");
    }
}

