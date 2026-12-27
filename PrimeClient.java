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
import java.util.Scanner;

public class PrimeClient {
    public static void main(String[] args) {
        try {
            Socket s = new Socket("localhost", 5000);

            Scanner sc = new Scanner(System.in);

            System.out.print("Enter a number: ");
            int n = sc.nextInt();

            PrintWriter out = new PrintWriter(
                s.getOutputStream(), true);

            BufferedReader in = new BufferedReader(
                new InputStreamReader(s.getInputStream()));

            out.println(n);

            System.out.println("Result: " + in.readLine());

            s.close();
        } catch (Exception e) {
            System.out.println("Connection Failed: " + e);
        }
    }
}