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

public class ExceptionHandling {
    public static void main(String[] args) {

        try {
            URL url = new URL("https://example.com");
            HttpURLConnection con =
                (HttpURLConnection) url.openConnection();

            con.setConnectTimeout(5000);

            int code = con.getResponseCode();

            if (code >= 400) {
                System.out.println("HTTP Server Error: " + code);
            } else {
                System.out.println("Connection Successful");
            }

            con.disconnect();

        } catch (MalformedURLException e) {
            System.out.println("Invalid URL");

        } catch (UnknownHostException e) {
            System.out.println("Network Host Not Found");

        } catch (SocketTimeoutException e) {
            System.out.println("Connection Timed Out");

        } catch (IOException e) {
            System.out.println("Connection Failed: " +
                               e.getMessage());
        }
    }
}

