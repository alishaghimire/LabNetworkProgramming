/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.alishakhatricp7;

/**
 *
 * @author Lenovo
 */

import java.net.*;

public class ServerSocketOptions {
    public static void main(String[] args) throws Exception {

        ServerSocket ss = new ServerSocket();

        ss.setSoTimeout(5000);
        ss.setReuseAddress(true);
        ss.setReceiveBufferSize(8192);

        ss.bind(new InetSocketAddress(6001));

        System.out.println("SO_TIMEOUT: " +
                           ss.getSoTimeout());

        System.out.println("SO_REUSEADDR: " +
                           ss.getReuseAddress());

        System.out.println("SO_RCVBUF: " +
                           ss.getReceiveBufferSize());

        ss.close();
    }
}
