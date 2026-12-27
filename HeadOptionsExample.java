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

public class HeadOptionsExample {
    public static void main(String[] args) throws Exception {
        URL url = new URL("https://httpbin.org/get");

        HttpURLConnection con =
            (HttpURLConnection) url.openConnection();

        con.setRequestMethod("HEAD");
        System.out.println("HEAD Response: " +
                           con.getResponseCode());
        con.disconnect();

        con = (HttpURLConnection) url.openConnection();
        con.setRequestMethod("OPTIONS");

        System.out.println("OPTIONS Response: " +
                           con.getResponseCode());

        System.out.println("Allowed Methods: " +
                           con.getHeaderField("Allow"));

        con.disconnect();
    }
}
