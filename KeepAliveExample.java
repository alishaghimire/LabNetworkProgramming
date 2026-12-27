/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.alishakhatricp4;

/**
 *
 * @author Lenovo
 */

import java.net.*;

public class KeepAliveExample {
    public static void main(String[] args) throws Exception {
        URL url = new URL("https://httpbin.org/get");

        for (int i = 1; i <= 3; i++) {
            HttpURLConnection con =
                (HttpURLConnection) url.openConnection();

            con.setRequestProperty("Connection", "keep-alive");

            System.out.println("Request: " + i);
            System.out.println("Response: " + con.getResponseCode());

            con.getInputStream().close();
            con.disconnect();
        }
    }
}
