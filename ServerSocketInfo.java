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

public class ServerSocketInfo {
    public static void main(String[] args) throws Exception {

        ServerSocket ss = new ServerSocket(6002);

        System.out.println("Local Address: " +
                           ss.getInetAddress());

        System.out.println("Local Port: " +
                           ss.getLocalPort());

        System.out.println("Bound: " + ss.isBound());

        System.out.println("Closed: " + ss.isClosed());

        ss.close();

        System.out.println("After Closing: " + ss.isClosed());
    }
}
