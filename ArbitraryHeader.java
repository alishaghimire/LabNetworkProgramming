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

public class ArbitraryHeader {
    public static void main(String[] args) throws Exception {
        URL url = new URL("https://www.google.com");
        URLConnection con = url.openConnection();

        System.out.println("Server: " +
                           con.getHeaderField("Server"));
        System.out.println("Content Type: " +
                           con.getHeaderField("Content-Type"));
        System.out.println("Connection: " +
                           con.getHeaderField("Connection"));
    }
}
