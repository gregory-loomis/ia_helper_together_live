package com.loomis;

import java.util.Scanner;

import com.loomis.crit_a.CritA_controller;

public class MainController {
    private final Scanner scan = new Scanner(System.in);
    private String[] menu;

    public MainController() {
        menu = Menus.getMainMenu();
        MainView view = new MainView(menu);
        int choice = -1;
        App.clearTerminal();
        while (choice != 0) {
            view.displayMenu();

            try {
                choice = scan.nextInt();
                App.clearTerminal();
                handleChoice(choice);
            } catch (Exception e) {
                App.clearTerminal();
                System.out.println(e.getMessage());
                choice = -1;
                System.out.println("You need to type a number");
                scan.nextLine();
            }
            
        }
        System.exit(0);
    }

    private void handleChoice(int choice) {
        switch (choice) {
            case 1 -> openCritA();
            case 2 -> System.out.println("TODO: CritB");
            case 3 -> System.out.println("TODO: CritC");
            case 4 -> System.out.println("TODO: CritD");
            case 5 -> System.out.println("TODO: CritE");
            case 6 -> System.out.println("TODO: Appendix");
            case 0 -> System.out.println("Goodbye");
            default -> System.out.println("Unknown menu item");
        }
        System.out.println();
    }

    private CritA_controller openCritA(){ return new CritA_controller();}
}
