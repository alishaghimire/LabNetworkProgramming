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

public class CookieStoreExample {
    public static void main(String[] args) {
        CookieManager cm = new CookieManager();
        CookieStore store = cm.getCookieStore();

        HttpCookie c = new HttpCookie("user", "Alisha");
        c.setDomain("example.com");

        store.add(URI.create("https://example.com"), c);

        System.out.println("Cookies: " + store.getCookies());

        store.remove(URI.create("https://example.com"), c);
        System.out.println("After Removing: " + store.getCookies());
    }
}

