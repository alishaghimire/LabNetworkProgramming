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

public class GetPostExample {
    public static void main(String[] args) throws Exception {
        URL url = new URL("https://httpbin.org/post");

        HttpURLConnection con =
            (HttpURLConnection) url.openConnection();

        con.setRequestMethod("POST");
        con.setDoOutput(true);

        String data = "name=Alisha";

        OutputStream os = con.getOutputStream();
        os.write(data.getBytes("UTF-8"));
        os.close();

        System.out.println("POST Response: " +
                           con.getResponseCode());

        con.disconnect();

        url = new URL("https://httpbin.org/get");
        con = (HttpURLConnection) url.openConnection();

        con.setRequestMethod("GET");

        System.out.println("GET Response: " +
                           con.getResponseCode());

        con.disconnect();
    }
}

