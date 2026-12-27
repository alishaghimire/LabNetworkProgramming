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

public class SocketOptions {
    public static void main(String[] args) throws Exception {

        Socket s = new Socket();

        s.setTcpNoDelay(true);
        s.setSoLinger(true, 10);
        s.setSoTimeout(5000);
        s.setReceiveBufferSize(8192);
        s.setSendBufferSize(8192);
        s.setKeepAlive(true);
        s.setOOBInline(true);
        s.setReuseAddress(true);
        s.setTrafficClass(0x10);

        System.out.println("TCP_NODELAY: " + s.getTcpNoDelay());
        System.out.println("SO_LINGER: " + s.getSoLinger());
        System.out.println("SO_TIMEOUT: " + s.getSoTimeout());
        System.out.println("SO_RCVBUF: " + s.getReceiveBufferSize());
        System.out.println("SO_SNDBUF: " + s.getSendBufferSize());
        System.out.println("SO_KEEPALIVE: " + s.getKeepAlive());
        System.out.println("OOBINLINE: " + s.getOOBInline());
        System.out.println("SO_REUSEADDR: " + s.getReuseAddress());
        System.out.println("IP_TOS: " + s.getTrafficClass());

        s.close();
    }
}

