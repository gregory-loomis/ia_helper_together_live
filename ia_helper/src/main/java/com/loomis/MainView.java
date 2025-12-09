package com.loomis;

public class MainView {
    private final String[] menu;

    public MainView(String[] menu){
        this.menu = menu;        
    }

    public void displayMenu(){        
        System.out.println("Main Menu");
        for(int i=0; i<menu.length-1; i++){
            System.out.println((i+1)+": " + menu[i]);
        }
        System.out.println("0: Exit");
        System.out.println();
        System.out.print("Choose: ");
    }
}
