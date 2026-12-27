/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.alishakhatricp4;

/**
 *
 * @author Lenovo
 */

import java.net.*;
import java.util.*;

public class RetrieveCookie {
    public static void main(String[] args) throws Exception {
        CookieManager cm = new CookieManager();
        CookieHandler.setDefault(cm);

        URL url = new URL("https://httpbin.org/cookies/set/name/Alisha");
        HttpURLConnection con =
            (HttpURLConnection) url.openConnection();

        con.getResponseCode();

        for (HttpCookie c : cm.getCookieStore().getCookies()) {
            System.out.println("Name: " + c.getName());
            System.out.println("Value: " + c.getValue());
            System.out.println("Domain: " + c.getDomain());
        }

        con.disconnect();
    }
}

