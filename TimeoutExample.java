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

public class TimeoutExample {
    public static void main(String[] args) {
        try {
            URL url = new URL("https://www.google.com");
            URLConnection con = url.openConnection();

            con.setRequestProperty("User-Agent", "Java Program");
            con.setRequestProperty("Accept", "text/html");

            con.setConnectTimeout(5000);
            con.setReadTimeout(5000);

            System.out.println("Connection Timeout: " +
                    con.getConnectTimeout());

            System.out.println("Read Timeout: " +
                    con.getReadTimeout());

            System.out.println("Connection Successful!");

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}