package com.system;

import com.system.controller.ControllerSystemBank;

import java.util.Scanner;


public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ControllerSystemBank controllerSystemBank = new ControllerSystemBank(sc);
        System.out.println("Sistema Bancario S");
        while (true) {
           controllerSystemBank.actionSystem();
        }
    }
}