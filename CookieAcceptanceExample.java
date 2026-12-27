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

public class CookieAcceptanceExample {
    public static void main(String[] args) {
        CookieManager cm = new CookieManager();

        cm.setCookiePolicy(CookiePolicy.ACCEPT_ALL);
        System.out.println("Policy: ACCEPT_ALL");

        cm.setCookiePolicy(CookiePolicy.ACCEPT_NONE);
        System.out.println("Policy: ACCEPT_NONE");

        cm.setCookiePolicy(
            CookiePolicy.ACCEPT_ORIGINAL_SERVER);
        System.out.println("Policy: ACCEPT_ORIGINAL_SERVER");
    }
}
