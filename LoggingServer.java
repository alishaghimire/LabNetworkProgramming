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
import java.io.*;
import java.util.logging.*;

public class LoggingServer {

    static Logger log = Logger.getLogger("ServerLog");

    public static void main(String[] args) throws Exception {

        FileHandler fh = new FileHandler("server.log", true);
        fh.setFormatter(new SimpleFormatter());
        log.addHandler(fh);
        log.setUseParentHandlers(false);

        ServerSocket ss = new ServerSocket(6003);
        log.info("Server Started");

        while (true) {
            Socket s = ss.accept();
            log.info("Client Connected");

            new Thread(() -> {
                try {
                    BufferedReader in = new BufferedReader(
                        new InputStreamReader(s.getInputStream()));

                    PrintWriter out = new PrintWriter(
                        s.getOutputStream(), true);

                    String msg = in.readLine();

                    log.info("Request Received: " + msg);

                    out.println("Message Received");

                    s.close();
                    log.info("Client Disconnected");

                } catch (Exception e) {
                    log.severe("Error: " + e.getMessage());
                }
            }).start();
        }
    }
}

