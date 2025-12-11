package com.loomis;

import java.util.Scanner;

public class Input {
    public static final Scanner SCAN = new Scanner(System.in);

    public static void close(){
        SCAN.close();
    }
}
