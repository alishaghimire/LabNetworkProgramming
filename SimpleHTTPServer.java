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

public class SimpleHTTPServer {
    public static void main(String[] args) {
        try {
            ServerSocket server = new ServerSocket(8080);
            System.out.println("Server Started...");
            System.out.println("Open http://localhost:8080");

            while (true) {
                Socket socket = server.accept();

                OutputStream out = socket.getOutputStream();

                File file = new File("D:\\index.html");

                if (file.exists()) {
                    FileInputStream fis = new FileInputStream(file);
                    byte[] data = fis.readAllBytes();
                    fis.close();

                    String header = "HTTP/1.1 200 OK\r\n" +
                        "Content-Type: text/html\r\n" +
                        "Content-Length: " + data.length +
                        "\r\n\r\n";

                    out.write(header.getBytes("UTF-8"));
                    out.write(data);
                } else {
                    String msg = "File Not Found";
                    out.write(("HTTP/1.1 404 Not Found\r\n" +
                        "Content-Length: " + msg.length() +
                        "\r\n\r\n" + msg).getBytes("UTF-8"));
                }

                out.flush();
                socket.close();
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}