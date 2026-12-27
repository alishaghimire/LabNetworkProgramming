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

public class HttpCookieExample {
    public static void main(String[] args) {
        HttpCookie cookie = new HttpCookie("user", "Alisha");

        System.out.println("Created: " + cookie);

        cookie.setValue("Khatri");
        System.out.println("Modified: " + cookie);

        cookie.setMaxAge(0);
        System.out.println("Expired: " + cookie);
    }
}

