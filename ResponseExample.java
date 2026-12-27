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

public class ResponseExample {
    public static void main(String[] args) {
        try {
            URL url = new URL("https://www.google.com");
            HttpURLConnection con =
                (HttpURLConnection) url.openConnection();

            System.out.println("Response Code: " +
                    con.getResponseCode());

            System.out.println("Response Message: " +
                    con.getResponseMessage());

            if (con.getErrorStream() != null) {
                System.out.println("Error Message:");

                System.out.println(
                    new String(con.getErrorStream().readAllBytes()));
            }

            con.disconnect();

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}