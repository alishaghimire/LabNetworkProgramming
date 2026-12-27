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

public class SocketInfo {
    public static void main(String[] args) throws Exception {
        Socket s = new Socket("example.com", 80);

        System.out.println("Remote Address: " + s.getInetAddress());
        System.out.println("Remote Port: " + s.getPort());
        System.out.println("Local Address: " + s.getLocalAddress());
        System.out.println("Local Port: " + s.getLocalPort());

        s.close();
    }
}
