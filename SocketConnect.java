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

public class SocketConnect {
    public static void main(String[] args) throws Exception {

        Socket s = new Socket();

        System.out.println("Socket Created");
        System.out.println("Connected: " + s.isConnected());

        InetSocketAddress address =
            new InetSocketAddress("example.com", 80);

        s.connect(address);

        System.out.println("Connected: " + s.isConnected());
        System.out.println("Remote Address: " + s.getRemoteSocketAddress());

        s.close();
    }
}

