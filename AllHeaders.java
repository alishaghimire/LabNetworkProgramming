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
import java.util.*;

public class AllHeaders {
    public static void main(String[] args) throws Exception {
        URL url = new URL("https://www.google.com");
        URLConnection con = url.openConnection();

        Map<String, List<String>> headers =
            con.getHeaderFields();

        for (Map.Entry<String, List<String>> entry :
             headers.entrySet()) {
            System.out.println(entry.getKey() + ": " +
                               entry.getValue());
        }
    }
}
