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

public class SocketConstructor {
    public static void main(String[] args) throws Exception {

        Socket s1 = new Socket();
        System.out.println("Empty Socket: " + s1);

        Socket s2 = new Socket(
            "example.com", 80);
        System.out.println("Hostname Socket: " + s2);

        Socket s3 = new Socket(
            InetAddress.getByName("example.com"), 80);
        System.out.println("IP Socket: " + s3);

        s1.close();
        s2.close();
        s3.close();
    }
}
