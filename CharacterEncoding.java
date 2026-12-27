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
import java.nio.charset.*;

public class CharacterEncoding {
    public static void main(String[] args) throws Exception {
        URL url = new URL("https://example.com");
        URLConnection con = url.openConnection();

        BufferedReader br = new BufferedReader(
            new InputStreamReader(
                con.getInputStream(), StandardCharsets.UTF_8));

        String line;
        while ((line = br.readLine()) != null) {
            System.out.println(line);
        }

        br.close();
    }
}
