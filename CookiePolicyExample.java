/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.alishakhatricp4;

import java.net.*;
/**
 *
 * @author Lenovo
 */
public class CookiePolicyExample {
    public static void main(String[] args) {

        CookieManager cm = new CookieManager();

        cm.setCookiePolicy(new CookiePolicy() {
            @Override
            public boolean shouldAccept(URI uri, HttpCookie cookie) {
                String host = uri.getHost();

                return host != null && !host.endsWith(".gov");
            }
        });

        CookieHandler.setDefault(cm);

        System.out.println("Custom Cookie Policy Set");
        System.out.println("Cookies from .gov are blocked.");
        System.out.println("Other cookies are allowed.");
    }
}
