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

public class HeaderSpecific {
    public static void main(String[] args) throws Exception {
        URL url = new URL("https://www.google.com");
        URLConnection con = url.openConnection();

        System.out.println("Content Type: " + con.getContentType());
        System.out.println("Content Length: " + con.getContentLength());
        System.out.println("Last Modified: " + con.getLastModified());
        System.out.println("Date: " + con.getDate());
    }
}

