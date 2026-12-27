/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.alishakhatricp6;

/**
 *
 * @author Lenovo
 */

import java.net.*;
import java.io.*;

public class DaytimeClient {
    public static void main(String[] args) throws Exception {
        Socket s = new Socket("localhost", 5001);

        BufferedReader in = new BufferedReader(
            new InputStreamReader(s.getInputStream()));

        System.out.println("Date and Time: " + in.readLine());

        s.close();
    }
}
